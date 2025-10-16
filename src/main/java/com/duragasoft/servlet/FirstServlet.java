package com.duragasoft.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.*;

@WebServlet("/first")
public class FirstServlet extends HttpServlet implements Servlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// get the request parameters 
		String sid=request.getParameter("sid");
		String sname=request.getParameter("sname");
		
		
		//Create Cookie object for each request parameter
		//Cookie for sid
		Cookie c1=new Cookie("sid",sid);
		//Cookie for sname
		Cookie c2=new Cookie("sname",sname);
		
		// add the Cookies to the response object
		response.addCookie(c1);
		response.addCookie(c2);
		
		
		RequestDispatcher requestDispatcher=request.getRequestDispatcher("form2.html");
		requestDispatcher.forward(request, response);
				
	}
}
