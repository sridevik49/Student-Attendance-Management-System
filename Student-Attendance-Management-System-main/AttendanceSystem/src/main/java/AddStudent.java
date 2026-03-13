import java.sql.Connection;
import java.sql.PreparedStatement;

import com.attendance.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddStudent")
public class AddStudent extends HttpServlet {

protected void doPost(HttpServletRequest req, HttpServletResponse res) {
    try {
    	int sid = Integer.parseInt(req.getParameter("sid"));
        String name = req.getParameter("name");
        String roll = req.getParameter("roll");
        String dept = req.getParameter("dept");

        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO students(id, name, roll_no, department) VALUES (?,?,?,?)");

        ps.setInt(1, sid);
        ps.setString(2, name);
        ps.setString(3, roll);
        ps.setString(4, dept);

        ps.executeUpdate();
        res.getWriter().println("Student Added Successfully");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
