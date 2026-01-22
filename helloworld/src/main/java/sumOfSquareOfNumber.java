

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class sumOfSquareOfNumber
 */
@WebServlet("/sumOfSquareOfNumber")
public class sumOfSquareOfNumber extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/plain");
		String numberStr=request.getParameter("num");
		int number = Integer.parseInt(numberStr);
		
////		sumOfSquare obj = new sumOfSquare();
//		int sumOfs=obj.squares(number);
//		
//		response.getWriter().append("SumOfSquare: "+sumOfs)
		}

}
