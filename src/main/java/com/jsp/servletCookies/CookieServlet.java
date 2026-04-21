package com.jsp.servletCookies;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/cookie")
public class CookieServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email =req.getParameter("email");
		String pass =req.getParameter("pass");
		
		
		Cookie cookie1= new Cookie("email",email);
		Cookie cookie2 = new Cookie("password",pass);
		resp.addCookie(cookie1);
		resp.addCookie(cookie2);
		
		resp.sendRedirect("Greet.html");
	}

}
