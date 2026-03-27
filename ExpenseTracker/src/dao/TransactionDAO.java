package dao;

import db.DBConnection;
import model.Transaction;
import java.sql.*;

public class TransactionDAO {

    public static void addTransaction(Transaction t) {
        try (Connection conn = DBConnection.getConnection()) {

            String query = "INSERT INTO transactions(user_id, category_id, amount, type, date, description) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, t.userId);
            ps.setInt(2, t.categoryId);
            ps.setDouble(3, t.amount);
            ps.setString(4, t.type);
            ps.setDate(5, t.date);
            ps.setString(6, t.description);

            ps.executeUpdate();

            System.out.println("✅ Transaction Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewTransactions(int userId) {
        try (Connection conn = DBConnection.getConnection()) {

            String query = "SELECT * FROM transactions WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("transaction_id") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getString("type") + " | " +
                        rs.getDate("date") + " | " +
                        rs.getString("description")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void report(int userId) {
        try (Connection conn = DBConnection.getConnection()) {

            String query = "SELECT type, SUM(amount) FROM transactions WHERE user_id=? GROUP BY type";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n📊 Report:");
            while (rs.next()) {
                System.out.println(rs.getString(1) + " : " + rs.getDouble(2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


