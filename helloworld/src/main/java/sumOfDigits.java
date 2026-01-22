

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import helloworld.logic;

/**
 * Servlet implementation class sumOfDigits
 */
@WebServlet("/sumOfDigits")
public class sumOfDigits extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


	    response.setContentType("text/plain");
	    String numberStr = request.getParameter("num");
	 
	    int number = Integer.parseInt(numberStr);

	    logic obj = new logic();
	    int sum = obj.sumOfDigit(number);


	    response.getWriter().append("sum : " + sum);

		
	}

}
