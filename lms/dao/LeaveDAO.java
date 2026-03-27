package com.lms.dao;

import com.lms.model.Leave;
import com.lms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    // CREATE
    public void addLeave(Leave leave) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO leave_requests(employee_name, leave_type, start_date, end_date, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, leave.getEmployeeName());
            ps.setString(2, leave.getLeaveType());
            ps.setString(3, leave.getStartDate());
            ps.setString(4, leave.getEndDate());
            ps.setString(5, leave.getStatus());

            ps.executeUpdate();
            System.out.println("Leave Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Leave> getAllLeaves() {
        List<Leave> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM leave_requests";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Leave l = new Leave();
                l.setId(rs.getInt("id"));
                l.setEmployeeName(rs.getString("employee_name"));
                l.setLeaveType(rs.getString("leave_type"));
                l.setStartDate(rs.getString("start_date"));
                l.setEndDate(rs.getString("end_date"));
                l.setStatus(rs.getString("status"));

                list.add(l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void updateLeave(int id, String status) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "UPDATE leave_requests SET status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Leave Updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteLeave(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "DELETE FROM leave_requests WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Leave Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
