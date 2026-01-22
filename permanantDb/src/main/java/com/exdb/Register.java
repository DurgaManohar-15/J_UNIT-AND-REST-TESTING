package com.exdb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		String name = request.getParameter("Username");
		String email = request.getParameter("email");
		String pass = request.getParameter("password");
		String cpass = request.getParameter("cpassword");
		
		PrintWriter out = response.getWriter();
		out.println(name);
		out.println(email);
		out.println(pass);
		out.println(cpass);
	}

}
