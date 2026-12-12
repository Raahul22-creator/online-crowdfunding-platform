package com.fundforward.dao;

import com.fundforward.config.DBConnection;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.sql.*;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CampaignDAOIntegrationTest {
    private static final CampaignDAO dao = new CampaignDAO();
    private int userId;
    private int campaignId;

    @BeforeEach
    void setUp() throws SQLException {
        Assumptions.assumeTrue(System.getenv("TEST_DB_URL") != null,
                "Set TEST_DB_URL to run database integration tests.");
        try (Connection c = DBConnection.getConnection()) {
            try (PreparedStatement p = c.prepareStatement(
                    "INSERT INTO users(full_name,email,password_hash) VALUES(?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                p.setString(1, "Integration Test");
                p.setString(2, "it-" + UUID.randomUUID() + "@example.test");
                p.setString(3, "test-only-hash");
                p.executeUpdate();
                try (ResultSet keys = p.getGeneratedKeys()) {
                    assertTrue(keys.next());
                    userId = keys.getInt(1);
                }
            }
            try (PreparedStatement p = c.prepareStatement(
                    "INSERT INTO campaigns(title,description,creator_name,creator_id,target_amount,status) VALUES(?,?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                p.setString(1, "Integration campaign");
                p.setString(2, "Created by automated integration test");
                p.setString(3, "Integration Test");
                p.setInt(4, userId);
                p.setBigDecimal(5, new BigDecimal("1000.00"));
                p.setString(6, "PENDING");
                p.executeUpdate();
                try (ResultSet keys = p.getGeneratedKeys()) {
                    assertTrue(keys.next());
                    campaignId = keys.getInt(1);
                }
            }
        }
    }

    @AfterEach
    void cleanUp() throws SQLException {
        if (campaignId == 0 && userId == 0) return;
        try (Connection c = DBConnection.getConnection()) {
            if (campaignId > 0) {
                try (PreparedStatement p = c.prepareStatement("DELETE FROM contributions WHERE campaign_id=?")) {
                    p.setInt(1, campaignId);
                    p.executeUpdate();
                }
                try (PreparedStatement p = c.prepareStatement("DELETE FROM campaigns WHERE id=?")) {
                    p.setInt(1, campaignId);
                    p.executeUpdate();
                }
            }
            if (userId > 0) {
                try (PreparedStatement p = c.prepareStatement("DELETE FROM users WHERE id=?")) {
                    p.setInt(1, userId);
                    p.executeUpdate();
                }
            }
        }
    }

    @Test
    void pendingCampaignCannotReceiveContribution() throws SQLException {
        assertFalse(dao.contribute(campaignId, userId, new BigDecimal("25.00")));
        assertContributionState(0, "0.00");
    }

    @Test
    void rejectedCampaignCannotReceiveContribution() throws SQLException {
        assertTrue(dao.updateStatus(campaignId, "REJECTED"));
        assertFalse(dao.contribute(campaignId, userId, new BigDecimal("25.00")));
        assertContributionState(0, "0.00");
    }

    @Test
    void approvedCampaignRecordsContributionAndUpdatesTotal() throws SQLException {
        assertTrue(dao.updateStatus(campaignId, "APPROVED"));
        assertTrue(dao.contribute(campaignId, userId, new BigDecimal("25.50")));
        assertContributionState(1, "25.50");
    }

    @Test
    void failedInsertRollsBackHistoryAndRaisedAmount() throws SQLException {
        assertTrue(dao.updateStatus(campaignId, "APPROVED"));
        assertThrows(SQLException.class,
                () -> dao.contribute(campaignId, Integer.MAX_VALUE, new BigDecimal("25.00")));
        assertContributionState(0, "0.00");
    }

    private void assertContributionState(int expectedRows, String expectedRaised) throws SQLException {
        try (Connection c = DBConnection.getConnection()) {
            try (PreparedStatement p = c.prepareStatement(
                    "SELECT COUNT(*) FROM contributions WHERE campaign_id=?")) {
                p.setInt(1, campaignId);
                try (ResultSet r = p.executeQuery()) {
                    assertTrue(r.next());
                    assertEquals(expectedRows, r.getInt(1));
                }
            }
            try (PreparedStatement p = c.prepareStatement(
                    "SELECT raised_amount FROM campaigns WHERE id=?")) {
                p.setInt(1, campaignId);
                try (ResultSet r = p.executeQuery()) {
                    assertTrue(r.next());
                    assertEquals(0, new BigDecimal(expectedRaised).compareTo(r.getBigDecimal(1)));
                }
            }
        }
    }
}
