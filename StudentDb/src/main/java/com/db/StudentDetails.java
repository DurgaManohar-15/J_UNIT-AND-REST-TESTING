package com.db;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

/**
 * Servlet implementation class StudentDetails
 */
@WebServlet("/StudentDetails")
public  class StudentDetails extends HttpServlet {
	static HashMap<Integer,Student> map = new HashMap<Integer,Student>();

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		int id=Integer.parseInt(request.getParameter("id"));
		String name =request.getParameter("name");
		String email = request.getParameter("email");
		String branch = request.getParameter("branch");
		
		PrintWriter out =  response.getWriter();
//		out.print("ID : "+id);
//		out.print(" NAME : "+name);
		
//		Storing our client data in map
	
		Student std = new Student(id,name,email,branch);
		
		map.put(id,std);
		out.print("Data Added Successfully...");
		
	}
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		Student std  = map.get(id);
		

		PrintWriter out =  resp.getWriter();
		out.println("id : "+std.getId());
		out.println("name : "+std.getName());
		out.println("email : "+std.getEmail());
		out.println("branch : "+std.getBranch());

	}

}