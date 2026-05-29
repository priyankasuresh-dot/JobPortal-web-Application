package dao;

import java.sql.*;
import model.User;

public class UserDAO {

    // 🔥 Common connection method
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // ✅ VERY IMPORTANT

        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jobportal",
                "root",
                "Priya@123");
    }

    // ✅ REGISTER
    public boolean register(User user) {
        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO user(name,email,password) VALUES(?,?,?)");

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();

            System.out.println("Inserted rows: " + rows);

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ LOGIN
    public User login(String email, String password) {
        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM user WHERE email=? AND password=?");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                return user;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}