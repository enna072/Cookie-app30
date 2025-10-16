package com.duragasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import jakarta.servlet.http.Cookie;


@WebServlet("/display")
public class DisplayServlet extends HttpServlet implements Servlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		
		//get the request parameter 
		String semail=request.getParameter("semail");
		String smobile=request.getParameter("smobile");
		//since the servlet is giving the final response, so no need to create Cookies for the last 2 parameters
		
		//now get all the Cookies data
		
		Cookie[] cookies=request.getCookies();
		String sid=cookies[0].getValue();
		String sname=cookies[1].getValue();
		String squal=cookies[2].getValue();
		String saddr=cookies[3].getValue();
		
		
		out.println("<html>");
		out.println("<body>");
		out.println("<h1 style='color:red' align='center'> Durga software solution</h1>");
		out.println("<h2 style='color:blue' align='ceneter'>Student Registration details</h2>");
		out.println("<table align='center' border='1'>");
		out.println("<tr><th>Student ID</th><td>"+sid+"</td></tr>");
		out.println("<tr><th>Student Name</th><td>"+sname +"</td></tr>");
		out.println("<tr><th>Student Qualification</th><td>"+squal +"</td></tr>");
		out.println("<tr><th>Address</th><td>"+saddr +"</td></tr>");
		out.println("<tr><th>Email</th><td>"+semail +"</td></tr>");
		out.println("<tr><th>Mobile</th><td>"+ smobile+"</td></tr>");
		out.println("</table></body></html>");
		
		
		
	}

}
