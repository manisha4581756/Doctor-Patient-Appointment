//package com.hms.user.servlet;
//
//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
///**
// * Servlet implementation class ViewAppointmentServlet
// */
//@WebServlet("/ViewAppointmentServlet")
//public class ViewAppointmentServlet extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public ViewAppointmentServlet() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}

//}

package com.hms.user.servlet;
import com.hms.entity.User;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import com.hms.entity.User;

@WebServlet("/viewAppointment")   // ✅ clean URL
public class ViewAppointmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("userObj");

        if (user == null) {
            response.sendRedirect("user_login.jsp");
            return;
        }

        // ✅ fetch data from DB
        AppointmentDAO dao = new AppointmentDAO(DBConnection.getConn());
        List<Appointment> list = dao.getAllAppointmentByLoginUser(user.getId());

        // ✅ send data to JSP
        request.setAttribute("myAppointments", list);

        // ✅ open JSP page
        request.getRequestDispatcher("view_appointment.jsp").forward(request, response);
    }
}


