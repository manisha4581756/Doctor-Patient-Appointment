//package com.hms.admin.servlet;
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
//import com.hms.entity.Doctor;
//
//@WebServlet("/addDoctor")
//public class DoctorServlet extends HttpServlet{
//
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		
//		try {
//			
//			//get all data which is coming from doctor.jsp doctor details
//			String fullName = req.getParameter("fullName");
//			String dateOfBirth = req.getParameter("dateOfBirth");
//			String qualification = req.getParameter("qualification");
//			String specialist = req.getParameter("specialist");
//			String email = req.getParameter("email");
//			String phone = req.getParameter("phone");
//			String password = req.getParameter("password");
//			
//			
//			Doctor doctor = new Doctor(fullName, dateOfBirth, qualification, specialist, email, phone, password);
//			
//			DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
//			
//			boolean f = docDAO.registerDoctor(doctor);
//
//			HttpSession session = req.getSession();
//			
//			if(f==true) {
//				session.setAttribute("successMsg", "Doctor added Successfully");
//				resp.sendRedirect("admin/doctor.jsp");
//				
//			}
//			else {
//				session.setAttribute("errorMsg", "Something went wrong on server!");
//				resp.sendRedirect("admin/doctor.jsp");
//			}
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		
//	}
//
//	
//}

package com.hms.admin.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;

@WebServlet("/addDoctor")
public class DoctorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
            // Get all data from the Add Doctor form
            String fullName = req.getParameter("fullName");
            String dateOfBirth = req.getParameter("dateOfBirth");
            String qualification = req.getParameter("qualification");
            String specialist = req.getParameter("specialist");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String password = req.getParameter("password");

            // Validate mandatory fields
            if (fullName == null || fullName.isEmpty() ||
                dateOfBirth == null || dateOfBirth.isEmpty() ||
                phone == null || phone.isEmpty() ||
                password == null || password.isEmpty()) {

                session.setAttribute("errorMsg", "Please fill all mandatory fields");
                resp.sendRedirect("admin/doctor.jsp");
                return;
            }

            // Safe DOB conversion
         // Safe DOB conversion
            java.sql.Date dobDate = null;
            try {
                dobDate = java.sql.Date.valueOf(dateOfBirth);
            } catch (IllegalArgumentException e) {
                session.setAttribute("errorMsg", "Invalid date format.");
                resp.sendRedirect("admin/doctor.jsp");
                return;
            }

            // Create Doctor object
            Doctor doctor = new Doctor();
            doctor.setFullName(fullName);
            doctor.setDateOfBirth(dobDate);   // ✅ CORRECT
            doctor.setQualification(qualification);
            doctor.setSpecialist(specialist);
            doctor.setEmail(email);
            doctor.setPhone(phone);
            doctor.setPassword(password);

            // Insert into DB
            DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
            boolean success = docDAO.registerDoctor(doctor);

            if (success) {
                session.setAttribute("successMsg", "Doctor added successfully!");
            } else {
                session.setAttribute("errorMsg", "Something went wrong on the server!");
            }

            // Redirect back to doctor list page
            resp.sendRedirect("admin/doctor.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMsg", "Server Error: " + e.getMessage());
            resp.sendRedirect("admin/doctor.jsp");
        }
    }
}

