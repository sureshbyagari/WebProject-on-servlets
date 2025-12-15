

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;




@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private Connection con;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);

        String driver   = config.getInitParameter("driver");
        String url      = config.getInitParameter("url");
        String username = config.getInitParameter("username");
        String password = config.getInitParameter("password");

        try {
            Class.forName(driver);
            con = DriverManager.getConnection(url, username, password);

            System.out.println("DB Connection established: " + con);

        } catch (Exception e) {
            throw new ServletException("DB Connection Failed", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name     = request.getParameter("name");
        String uname    = request.getParameter("username");
        String pass     = request.getParameter("password");

        try (PreparedStatement st = con.prepareStatement(
                "INSERT INTO users(name, username, password) VALUES (?, ?, ?)")) {

            st.setString(1, name);
            st.setString(2, uname);
            st.setString(3, pass);

            st.executeUpdate();

            out.println("<h3>Registered Successfully</h3>");
            out.println("<a href='login.html'>Click here to Login</a>");

        } catch (SQLException e) {
            out.println("Query Error: " + e);
        }
    }

    @Override
    public void destroy() {
        try {
            if (con != null) con.close();
        } catch (SQLException ignored) {}
    }
}
