package com.hms.doctor.servlet;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;

@WebServlet("/doctorEditProfile")
public class DoctorEditProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
            String fullName = req.getParameter("fullName");
            String dateOfBirth = req.getParameter("dateOfBirth");
            String qualification = req.getParameter("qualification");
            String specialist = req.getParameter("specialist");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            int id = Integer.parseInt(req.getParameter("doctorId"));

            // ✅ SAFE DOB conversion
            Date dob = null;
            if (dateOfBirth != null && !dateOfBirth.isEmpty()) {
                dob = java.sql.Date.valueOf(dateOfBirth);
            }

            // ✅ Doctor object
            Doctor doctor = new Doctor();
            doctor.setId(id);
            doctor.setFullName(fullName);
            doctor.setDateOfBirth(dob);   // DATE, not String
            doctor.setQualification(qualification);
            doctor.setSpecialist(specialist);
            doctor.setEmail(email);
            doctor.setPhone(phone);

            DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
            boolean f = docDAO.editDoctorProfile(doctor);

            if (f) {
                Doctor updatedDoctor = docDAO.getDoctorById(id);
                session.setAttribute("doctorObj", updatedDoctor);
                session.setAttribute("successMsgForD", "Doctor updated successfully");
            } else {
                session.setAttribute("errorMsgForD", "Something went wrong on server!");
            }

            resp.sendRedirect("doctor/edit_profile.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMsgForD", "Server error occurred");
            resp.sendRedirect("doctor/edit_profile.jsp");
        }
    }
}
