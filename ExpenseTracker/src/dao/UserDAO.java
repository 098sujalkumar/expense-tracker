package dao;

import db.DBConnection;
import model.User;
import java.sql.*;

public class UserDAO {

    public static int register(User user) {
        try (Connection conn = DBConnection.getConnection()) {

            String query = "INSERT INTO users(name,email,password) VALUES (?,?,?)";

            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static int login(String email, String password) {
        try (Connection conn = DBConnection.getConnection()) {

            String query = "SELECT user_id FROM users WHERE email=? AND password=?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("user_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}

