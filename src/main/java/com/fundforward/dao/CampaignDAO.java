package com.fundforward.dao;

import com.fundforward.config.DBConnection;
import com.fundforward.model.Campaign;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class CampaignDAO {
    private Campaign map(ResultSet rs) throws SQLException {
        return new Campaign(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
                rs.getString("creator_name"), rs.getBigDecimal("target_amount"),
                rs.getBigDecimal("raised_amount"), rs.getString("status"));
    }

    public List<Campaign> getApprovedCampaigns() throws SQLException {
        List<Campaign> list = new ArrayList<>();
        String sql = "SELECT * FROM campaigns WHERE status='APPROVED' ORDER BY created_at DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public List<Campaign> getAllCampaigns() throws SQLException {
        List<Campaign> list = new ArrayList<>();
        String sql = "SELECT * FROM campaigns ORDER BY created_at DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public boolean create(String title, String description, String creator, int creatorId, BigDecimal target)
            throws SQLException {
        String sql = "INSERT INTO campaigns(title,description,creator_name,creator_id,target_amount) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, description);
            ps.setString(3, creator);
            ps.setInt(4, creatorId);
            ps.setBigDecimal(5, target);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean updateStatus(int id, String status) throws SQLException {
        if (!"APPROVED".equals(status) && !"REJECTED".equals(status)) return false;
        String sql = "UPDATE campaigns SET status=? WHERE id=? AND status='PENDING'";
        try (Connection c = DBConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean contribute(int campaignId, int userId, BigDecimal amount) throws SQLException {
        if (campaignId <= 0 || userId <= 0 || amount == null || amount.signum() <= 0 || amount.scale() > 2) {
            return false;
        }

        String check = "SELECT id FROM campaigns WHERE id=? AND status='APPROVED' FOR UPDATE";
        String insert = "INSERT INTO contributions(campaign_id,user_id,amount) VALUES(?,?,?)";

        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                try (PreparedStatement p = c.prepareStatement(check)) {
                    p.setInt(1, campaignId);
                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next()) {
                            c.rollback();
                            return false;
                        }
                    }
                }

                try (PreparedStatement p = c.prepareStatement(insert)) {
                    p.setInt(1, campaignId);
                    p.setInt(2, userId);
                    p.setBigDecimal(3, amount);
                    p.executeUpdate();
                }

                updateRaisedAmount(c, campaignId, amount);
                c.commit();
                return true;
            } catch (SQLException | RuntimeException e) {
                try {
                    c.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }

    // Kept protected so integration tests can simulate a failure after the history insert.
    protected void updateRaisedAmount(Connection c, int campaignId, BigDecimal amount) throws SQLException {
        String sql = "UPDATE campaigns SET raised_amount=raised_amount+? WHERE id=? AND status='APPROVED'";
        try (PreparedStatement p = c.prepareStatement(sql)) {
            p.setBigDecimal(1, amount);
            p.setInt(2, campaignId);
            if (p.executeUpdate() != 1) throw new SQLException("Campaign funding total was not updated.");
        }
    }

    public List<Map<String, Object>> getUserContributions(int userId) throws SQLException {
        List<Map<String, Object>> rows = new ArrayList<>();
        String sql = "SELECT c.title, ct.amount, ct.created_at FROM contributions ct JOIN campaigns c ON ct.campaign_id=c.id WHERE ct.user_id=? ORDER BY ct.created_at DESC";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, userId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    Map<String, Object> row = new HashMap<>();
                    row.put("title", r.getString("title"));
                    row.put("amount", r.getBigDecimal("amount"));
                    row.put("date", r.getTimestamp("created_at"));
                    rows.add(row);
                }
            }
        }
        return rows;
    }
}
