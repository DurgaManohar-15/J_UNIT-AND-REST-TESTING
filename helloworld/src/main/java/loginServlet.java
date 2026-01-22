

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class loginServlet
 */
@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
		String name = request.getParameter("username");
		String pass= request.getParameter("password");
		
//		response.setContentType("text/html");
		
		if(name.equals("admin")&& pass.equals("admin123")) {
			response.getWriter().append("<h1>Login Success Full</h1>");
			response.getWriter().append(" Name: "+name+"  password : "+pass);
		}else {
			response.getWriter().append("Login Failed");		}
	}

}
