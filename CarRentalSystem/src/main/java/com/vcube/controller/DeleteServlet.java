package com.vcube.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.dao.CustomerDao;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username=request.getParameter("u");
		CustomerDao ds=new CustomerDao();
		String status=ds.delete(username);
		if(status.equals("success")) {
			System.out.println("delete successful");
			response.sendRedirect("AdminHome.jsp");
		}else {
			System.out.println("somethingb went wrong with delete");
			response.sendRedirect("AdminHome.jsp");
		}
	}

}
