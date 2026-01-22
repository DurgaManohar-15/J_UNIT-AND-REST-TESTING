package com.exdb;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
;

/**
 * Servlet implementation class TestingClass
 */
@WebServlet("/TestingClass")
public class TestingClass extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=request.getParameter("name");
		String branch=request.getParameter("branch");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=	DriverManager.getConnection("jdbc:mysql://localhost:3306/stdetails","root","8328291394");
		
		System.out.print(con);
		
		PreparedStatement pst=con.prepareStatement("insert into table student values()");
		pst.setString(1,name );
		pst.setString(2, branch);
		
		int count=pst.executeUpdate();
		
		System.out.println("Updated---->"+count);
		response.setContentType("text/html");
		response.getWriter().write("<h1>updated: rows -> </h1>"+count);
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
