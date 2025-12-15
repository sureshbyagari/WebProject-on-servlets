
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		String pid=request.getParameter("pid");
		String pname=request.getParameter("pname");
		String prize=request.getParameter("prize");
		out.println("<table border>");
		out.println("<tr><th>product id</th><td>"+pid+"</td></tr>");
		out.println("<tr><th>product name</th><td>"+pname+"</td></tr>");
		out.println("<tr><th>product prize</th><td>"+prize+"</td></tr>");
		out.println("</table>");
		

	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
