//package com.hms.doctor.servlet;
//
//import java.io.IOException;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import com.hms.dao.DoctorDAO;
//import com.hms.db.DBConnection;
//
//@WebServlet("/doctorChangePassword")
//public class DoctorChangePassword extends HttpServlet {
//
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//
//		int doctorId = Integer.parseInt(req.getParameter("doctorId"));
//		String newPassword = req.getParameter("newPassword");
//		String oldPassword = req.getParameter("oldPassword");
//
//		DoctorDAO doctorDAO = new DoctorDAO(DBConnection.getConn());
//
//		HttpSession session = req.getSession();
//
//		if (doctorDAO.checkOldPassword(doctorId, oldPassword)) {
//
//			if (doctorDAO.changePassword(doctorId, newPassword)) {
//				
//				session.setAttribute("successMsg", "Password change successfully.");
//				resp.sendRedirect("doctor/edit_profile.jsp");
//
//			} else {
//				
//				session.setAttribute("errorMsg", "Something went wrong on server!");
//				resp.sendRedirect("doctor/edit_profile.jsp");
//
//			}
//
//		} else {
//			session.setAttribute("errorMsg", "Old Password not match");
//			resp.sendRedirect("doctor/edit_profile.jsp");
//
//		}
//	}
//
//}

package com.hms.doctor.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;

@WebServlet("/doctorChangePassword")
public class DoctorChangePassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
            int doctorId = Integer.parseInt(req.getParameter("doctorId"));
            String oldPassword = req.getParameter("oldPassword");
            String newPassword = req.getParameter("newPassword");

            // basic validation
            if (oldPassword == null || newPassword == null ||
                oldPassword.isEmpty() || newPassword.isEmpty()) {

                session.setAttribute("errorMsg", "All fields are required");
                resp.sendRedirect("doctor/edit_profile.jsp");
                return;
            }

            DoctorDAO doctorDAO = new DoctorDAO(DBConnection.getConn());

            if (doctorDAO.checkOldPassword(doctorId, oldPassword)) {

                if (doctorDAO.changePassword(doctorId, newPassword)) {

                    session.setAttribute("successMsg", "Password changed successfully. Please login again.");
                    
                    // security best practice
                    session.invalidate();
                    resp.sendRedirect("doctor/login.jsp");

                } else {
                    session.setAttribute("errorMsg", "Something went wrong on server!");
                    resp.sendRedirect("doctor/edit_profile.jsp");
                }

            } else {
                session.setAttribute("errorMsg", "Old password does not match");
                resp.sendRedirect("doctor/edit_profile.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMsg", "Invalid request");
            resp.sendRedirect("doctor/edit_profile.jsp");
        }
    }
}

