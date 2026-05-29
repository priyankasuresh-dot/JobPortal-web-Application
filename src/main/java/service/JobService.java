package service;

import java.sql.*;
import java.util.*;

import org.springframework.stereotype.Service;
import model.Job;

@Service   // 🔥 VERY IMPORTANT
public class JobService {

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jobportal",
                "root",
                "Priya@123");
    }

    // ✅ ADD JOB
    public void addJob(Job job) {
        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO job(title,description,location) VALUES(?,?,?)");

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getDescription());
            ps.setString(3, job.getLocation());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ FIXES: getJobs()
    public List<Job> getJobs() {

        List<Job> list = new ArrayList<>();

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM job");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job j = new Job();

                j.setId(rs.getInt("id"));
                j.setTitle(rs.getString("title"));
                j.setDescription(rs.getString("description"));
                j.setLocation(rs.getString("location"));

                list.add(j);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ FIXES: apply()
    public void apply(int userId, int jobId) {

        try {
            Connection con = getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO applications(user_id, job_id) VALUES(?,?)");

            ps.setInt(1, userId);
            ps.setInt(2, jobId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}