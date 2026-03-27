package com.lms.service;

import com.lms.dao.LeaveDAO;
import com.lms.model.Leave;

import java.util.List;

public class LeaveService {
    LeaveDAO dao = new LeaveDAO();

    public void applyLeave(Leave leave) {
        dao.addLeave(leave);
    }

    public List<Leave> viewLeaves() {
        return dao.getAllLeaves();
    }

    public void updateLeaveStatus(int id, String status) {
        dao.updateLeave(id, status);
    }

    public void deleteLeave(int id) {
        dao.deleteLeave(id);
    }
}
