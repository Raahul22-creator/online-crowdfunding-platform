package test;


import java.sql.Connection;
import com.crowdfund.config.DBConnection;

public class TestDB {

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.println("Database Connected Successfully!");
            System.out.println("Database: " +
                con.getCatalog());

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}