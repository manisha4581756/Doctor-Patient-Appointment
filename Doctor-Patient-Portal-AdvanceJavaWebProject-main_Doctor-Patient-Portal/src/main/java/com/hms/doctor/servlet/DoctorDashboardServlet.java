package com.hms.doctor.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;

@WebServlet("/doctor/dashboard")
public class DoctorDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Doctor doctor = (Doctor) session.getAttribute("doctorObj");

        if (doctor == null) {
            resp.sendRedirect("../doctor_login.jsp");
            return;
        }
        
        System.out.println("Logged Doctor ID: " + doctor.getId());

        AppointmentDAO dao = new AppointmentDAO(DBConnection.getConn());

        int total = dao.countAppointmentByDoctorId(doctor.getId());
        
        System.out.println("Total Appointments: " + total);

        req.setAttribute("totalAppointments", total);

        req.getRequestDispatcher("/doctor/index.jsp").forward(req, resp);
    }
}