<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.hms.entity.Appointment" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Doctor Appointments</title>

<!-- Bootstrap CDN -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body {
        background: #f4f7f9;
        font-family: 'Segoe UI', sans-serif;
    }

    .card {
        border-radius: 15px;
        box-shadow: 0 5px 15px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
        color: #2e7d32;
    }

    .table thead {
        background-color: #2e7d32;
        color: white;
    }

    .table tbody tr:hover {
        background-color: #e8f5e9;
        transition: 0.3s;
    }

    .status-pending {
        color: orange;
        font-weight: bold;
    }

    .status-approved {
        color: green;
        font-weight: bold;
    }

    .status-rejected {
        color: red;
        font-weight: bold;
    }
</style>

</head>

<body>

<div class="container mt-5">
    <div class="card p-4">
        <h2>🩺 Doctor Appointments</h2>

        <table class="table table-bordered table-hover text-center align-middle">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Gender</th>
                    <th>Age</th>
                    <th>Date</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Disease</th>
                    <th>Status</th>
                </tr>
            </thead>

            <tbody>
            <%
                List<Appointment> list = (List<Appointment>) request.getAttribute("apptList");
                int i = 1;

                if (list != null && !list.isEmpty()) {
                    for (Appointment a : list) {
            %>
                <tr>
                    <td><%= i++ %></td>
                    <td><%= a.getFullName() %></td>
                    <td><%= a.getGender() %></td>
                    <td><%= a.getAge() %></td>
                    <td><%= a.getAppointmentDate() %></td>
                    <td><%= a.getEmail() %></td>
                    <td><%= a.getPhone() %></td>
                    <td><%= a.getDiseases() %></td>

                    <td>
                        <%
                            String status = a.getStatus();
                            if ("Pending".equalsIgnoreCase(status)) {
                        %>
                            <span class="status-pending">Pending</span>
                        <%
                            } else if ("Approved".equalsIgnoreCase(status)) {
                        %>
                            <span class="status-approved">Approved</span>
                        <%
                            } else {
                        %>
                            <span class="status-rejected"><%= status %></span>
                        <%
                            }
                        %>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="9" class="text-danger">No Appointments Found</td>
                </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
</div>

</body>
</html>