package com.jsp.ojpms.controller;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.ojpms.dao.UserDao;
import com.jsp.ojpms.entity.User;

@WebServlet(value="/register")
public class RegisterController extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("pass");
		String role = req.getParameter("role");
		
		System.out.println("Name: "+name);
		System.out.println("Email: "+email);
		System.out.println("Pass: "+password);
		System.out.println("Role: "+role);

		User user = new User(name,email,password,role);
		UserDao.save(user);
		
		resp.sendRedirect("index.jsp");	
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String search = req.getParameter("search");
		if(search.equalsIgnoreCase("register")) {
			resp.sendRedirect("register.jsp");
		}else if(search.equalsIgnoreCase("home")) {
			resp.sendRedirect("home.jsp");			
		}
		else {
			resp.sendRedirect("https://www.google.com/search?q="+search);
		}
		
	}
} 
