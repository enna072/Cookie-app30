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

/**
 * Servlet implementation class SecondServlet
 */
@WebServlet("/second")
public class SecondServlet extends HttpServlet implements Servlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//get the request parameter firs
		String squal=request.getParameter("squal");
		String saddr=request.getParameter("saddr");
		
		
		//Create Cookie object for each request parameter
		//Cookie for squal
		Cookie c3=new Cookie("squal",squal);
		//Cookie for saddr
		Cookie c4=new Cookie("saddr",saddr);
		
		
		
		//add the Cookies to the response object
		response.addCookie(c3);
		response.addCookie(c4);
		
		RequestDispatcher requestDispatcher=request.getRequestDispatcher("form3.html");
		requestDispatcher.forward(request, response);
		
	}

}
