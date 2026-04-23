package com.hms.user.servlet;
import java.util.List;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;

@WebServlet("/addAppointment")
public class AppointmentServlet extends HttpServlet {
	
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
            // get logged-in user from session
            com.hms.entity.User user = (com.hms.entity.User) session.getAttribute("userObj");

            if (user == null) {
                resp.sendRedirect("user_login.jsp");
                return;
            }

            int userId = user.getId();

            AppointmentDAO dao = new AppointmentDAO(DBConnection.getConn());

            List<Appointment> myAppointments = dao.getAllAppointmentByLoginUser(userId);

            req.setAttribute("myAppointments", myAppointments);

            // 👉 SAME JSP
          req.getRequestDispatcher("user_appointment.jsp").forward(req, resp);
//            resp.sendRedirect("addAppointment");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
        	com.hms.entity.User user = (com.hms.entity.User) session.getAttribute("userObj");

        	if (user == null) {
        	    resp.sendRedirect("user_login.jsp");
        	    return;
        	}

        	int userId = user.getId();
        	String fullName = req.getParameter("fullName");
            String gender = req.getParameter("gender");

            // ✅ FIX: age should be int
            int age = Integer.parseInt(req.getParameter("age"));

            // ✅ FIX: appointmentDate should be Date
            Date appointmentDate = Date.valueOf(
                    req.getParameter("appointment_date")
            );

            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String diseases = req.getParameter("diseases");

            String doctorIdStr = req.getParameter("doctor_id");

            if (doctorIdStr == null || doctorIdStr.isEmpty()) {
                session.setAttribute("errorMsg", "Please select a doctor");
                resp.sendRedirect("user_appointment.jsp");
                return;
            }

            int doctorId = Integer.parseInt(doctorIdStr);


            String address = req.getParameter("address");

            Appointment appointment = new Appointment( userId,
                    fullName,
                    gender,
                    age,
                    appointmentDate,
                    email,
                    phone,
                    diseases,
                    doctorId,
                    address,
                    "Pending"
            );

            AppointmentDAO dao = new AppointmentDAO(DBConnection.getConn());

            boolean f = dao.addAppointment(appointment);

            if (f) {
                session.setAttribute("successMsg", "Appointment recorded successfully!");
            } else {
                session.setAttribute("errorMsg", "Something went wrong on server!");
            }

            // Fetch all appointments for the user
            List<Appointment> myAppointments = dao.getAllAppointmentByLoginUser(userId);

         // Set as request attribute
         req.setAttribute("myAppointments", myAppointments);

         // Forward to JSP (same request)
         req.getRequestDispatcher("user_appointment.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute(
                    "errorMsg",
                    "Something went wrong on server!"
            );
            resp.sendRedirect("user_appointment.jsp");
        }
    }
	
//	@Override
//	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//	        throws ServletException, IOException {
//
//	    HttpSession session = req.getSession();
//
//	    try {
//	        int userId = Integer.parseInt(req.getParameter("user_id")); // match JSP
//	        String fullName = req.getParameter("fullName"); // match JSP
//	        String gender = req.getParameter("gender");
//	        int age = Integer.parseInt(req.getParameter("age"));
//	        Date appointmentDate = Date.valueOf(req.getParameter("appointment_date"));
//	        String email = req.getParameter("email");
//	        String phone = req.getParameter("phone");
//	        String diseases = req.getParameter("diseases");
//
//	        String doctorIdStr = req.getParameter("doctor_id");
//	        if (doctorIdStr == null || doctorIdStr.isEmpty()) {
//	            session.setAttribute("errorMsg", "Please select a doctor");
//	            resp.sendRedirect("user_appointment.jsp");
//	            return;
//	        }
//	        int doctorId = Integer.parseInt(doctorIdStr);
//
//	        String address = req.getParameter("address");
//
//	        Appointment appointment = new Appointment(
//	                userId, fullName, gender, age, appointmentDate,
//	                email, phone, diseases, doctorId, address, "Pending"
//	        );
//
//	        AppointmentDAO dao = new AppointmentDAO(DBConnection.getConn());
//	        boolean f = dao.addAppointment(appointment);
//
//	        if (f) {
//	            session.setAttribute("successMsg", "Appointment recorded successfully!");
//	        } else {
//	            session.setAttribute("errorMsg", "Something went wrong on server!");
//	        }
//
//	        // Fetch all appointments for the user
////	        List<Appointment> myAppointments = dao.getAllAppointmentByLoginUser(userId);
////	        session.setAttribute("myAppointments", myAppointments);
////
////	        resp.sendRedirect("user_appointment.jsp");
//	        
//	     // After successful add
//	        List<Appointment> myAppointments = dao.getAllAppointmentByLoginUser(userId);
//
//	        // Use request attribute instead of session
//	        req.setAttribute("myAppointments", myAppointments);
//
//	        // Forward to JSP (not redirect)
//	        req.getRequestDispatcher("user_appointments.jsp").forward(req, resp);
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        session.setAttribute("errorMsg", "Something went wrong on server!");
//	        resp.sendRedirect("user_appointment.jsp");
//	    }
//	}
}
