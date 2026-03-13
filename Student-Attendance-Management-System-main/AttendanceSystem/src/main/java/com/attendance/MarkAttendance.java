package com.attendance;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MarkAttendance")
public class MarkAttendance extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        res.setContentType("text/html");

        try {
            int sid = Integer.parseInt(req.getParameter("sid"));
            String date = req.getParameter("date");
            String status = req.getParameter("status");

            Connection con = DBConnection.getConnection();

            // 🔹 Check student exists & get name
            PreparedStatement checkPs =
                con.prepareStatement("SELECT name FROM students WHERE id = ?");
            checkPs.setInt(1, sid);
            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                res.getWriter().println(
                    "<h3 style='color:red'>Student ID not found</h3>");
                return;
            }

            String name = rs.getString("name");

            // 🔹 Insert attendance
            PreparedStatement ps =
                con.prepareStatement(
                    "INSERT INTO attendancee (student_id, name, date, status) VALUES (?,?,?,?)");

            ps.setInt(1, sid);
            ps.setString(2, name);
            ps.setString(3, date);
            ps.setString(4, status);

            int i = ps.executeUpdate();

            if (i > 0) {
                res.getWriter().println(
                    "<h3 style='color:green'>Attendance Marked Successfully</h3>");
            } else {
                res.getWriter().println(
                    "<h3 style='color:red'>Failed to mark attendance</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println(
                "<h3 style='color:red'>Error occurred</h3>");
        }
    }
}
