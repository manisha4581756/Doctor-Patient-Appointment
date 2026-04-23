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

//@WebServlet("/deleteDoctor")
//public class DeleteDoctorServlet extends HttpServlet {
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//            throws ServletException, IOException {
//
//        HttpSession session = req.getSession();
//
//        try {
//            String idParam = req.getParameter("id");
//
//            if (idParam == null || idParam.isEmpty()) {
//                session.setAttribute("errorMsg", "Invalid Doctor ID!");
//                resp.sendRedirect("admin/view_doctor.jsp");
//                return;
//            }
//
//            int id = Integer.parseInt(idParam);
//
//            DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
//            boolean isDeleted = docDAO.deleteDoctorById(id);
//
//            if (isDeleted) {
//                session.setAttribute("successMsg", "Doctor deleted successfully.");
//            } else {
//                session.setAttribute("errorMsg", "Doctor not found or deletion failed!");
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            session.setAttribute("errorMsg", "Server error occurred!");
//        }
//
//        resp.sendRedirect("admin/view_doctor.jsp");
//    }
//}
//

@WebServlet("/deleteDoctor")
public class DeleteDoctorServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        try {
            String idParam = req.getParameter("id");
            System.out.println("DeleteDoctorServlet received id: " + idParam); // Debug

            if (idParam == null || idParam.isEmpty()) {
                session.setAttribute("errorMsg", "Invalid Doctor ID!");
                resp.sendRedirect(req.getContextPath() + "/admin/view_doctor.jsp");
                return;
            }

            int id = Integer.parseInt(idParam);

            DoctorDAO docDAO = new DoctorDAO(DBConnection.getConn());
            boolean isDeleted = docDAO.deleteDoctorById(id);

            if (isDeleted) {
                session.setAttribute("successMsg", "Doctor deleted successfully.");
            } else {
                session.setAttribute("errorMsg", "Doctor not found or deletion failed!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMsg", "Server error occurred!");
        }

        resp.sendRedirect(req.getContextPath() + "/admin/view_doctor.jsp");
    }
}

