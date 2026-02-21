package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.vcube.dao.CustomerDao;
import com.vcube.model.CustomerModel;


@WebServlet("/EditCustomerServlet")
public class EditCustomerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 CustomerModel c = new CustomerModel();
	        c.setName(request.getParameter("name"));
	        c.setEmail(request.getParameter("email"));
	        c.setPhone(request.getParameter("phone"));
	        c.setPassword(request.getParameter("password"));
	        c.setUsername(request.getParameter("username"));
	        c.setServiceType(request.getParameter("servicetype"));
	        CustomerDao dao = new CustomerDao();
	        String status=dao.update(c);
	        if(status.equals("success")) {
	        	System.out.println("edit sucessfully");
	        	response.sendRedirect("AdminHome.jsp");
	        }else {
	        	response.sendRedirect("AdminHome.jsp");
	        	
	        }



}
}
