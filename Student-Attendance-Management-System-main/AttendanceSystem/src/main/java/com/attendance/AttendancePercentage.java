package com.attendance;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AttendancePercentage")
public class AttendancePercentage extends HttpServlet {

    public AttendancePercentage() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");

        try {
            int sid = Integer.parseInt(req.getParameter("sid"));

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT COUNT(*) AS total, " +
                "SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END) AS present " +
                "FROM attendancee WHERE student_id=?"
            );

            ps.setInt(1, sid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int total = rs.getInt("total");
                int present = rs.getInt("present");

                double percentage = (total == 0) ? 0 :
                        (present * 100.0) / total;

                res.getWriter().println("<h2>Attendance Percentage</h2>");
                res.getWriter().println("Total Days: " + total + "<br>");
                res.getWriter().println("Present Days: " + present + "<br>");
                res.getWriter().println("Percentage: " +
                        String.format("%.2f", percentage) + "%");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("<h3>Error calculating attendance</h3>");
        }
    }
}
