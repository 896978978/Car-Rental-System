package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.vcube.dao.CustomerDao;
import com.vcube.model.CustomerModel;

@WebServlet("/CustomerRegisterServlet")
public class CustomerRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CustomerModel md=new CustomerModel();
	
		md.setName(request.getParameter("name"));
		md.setEmail(request.getParameter("email"));
		md.setPhone(request.getParameter("phone"));
		md.setUsername(request.getParameter("username"));
		md.setPassword(request.getParameter("password"));
		md.setServiceType(request.getParameter("serviceType"));
		CustomerDao cs=new CustomerDao();
		String status=cs.registerCustomer(md);
		if(status.equals("success")) {
		
			// or better: session.setAttribute("customerId", customer.getCustomerId());

			System.out.println("Registration Successful");
			response.sendRedirect("CustomerLogin.jsp");
		}else {
			RequestDispatcher rd = request.getRequestDispatcher("CustomerRegistration.jsp");
            rd.forward(request, response);
		}
	}

}
