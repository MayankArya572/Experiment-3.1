import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String searchId = request.getParameter("id");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/companydb", "root", "root");

            String query = (searchId != null && !searchId.isEmpty())
                    ? "SELECT * FROM employees WHERE id = ?"
                    : "SELECT * FROM employees";

            PreparedStatement ps = con.prepareStatement(query);
            if (searchId != null && !searchId.isEmpty()) ps.setInt(1, Integer.parseInt(searchId));
            ResultSet rs = ps.executeQuery();

            out.println("<h2>Employee Records</h2>");
            out.println("<form method='get' action='EmployeeServlet'>");
            out.println("Search by ID: <input type='text' name='id'/>");
            out.println("<input type='submit' value='Search'/></form><br>");
            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Salary</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("id") + "</td><td>"
                        + rs.getString("name") + "</td><td>"
                        + rs.getDouble("salary") + "</td></tr>");
            }
            out.println("</table>");
            con.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}