
package in.kit.wad.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.kit.wad.model.User;
import in.kit.wad.util.DBUtil;

public class UserDAO {

    // Method 1: Register user
    public boolean register(User u) {

        String sql = "INSERT INTO sports_users "
                   + "(username, password, email) VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {

            System.err.println("Registration Database Error:");
            e.printStackTrace();

            return false;

        } catch (Exception e) {

            System.err.println("Registration Error:");
            e.printStackTrace();

            return false;
        }
    }

    // Method 2: Login user
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM sports_users "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {

            System.err.println("Login Error:");
            e.printStackTrace();

            return false;
        }
    }

    // Method 3: Display all registered users
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT id, username, email FROM sports_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                users.add(u);
            }

        } catch (Exception e) {

            System.err.println("Display Users Error:");
            e.printStackTrace();
        }

        return users;
    }
}
