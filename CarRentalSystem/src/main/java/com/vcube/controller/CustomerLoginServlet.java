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

@WebServlet("/CustomerLoginServlet")
public class CustomerLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 // Get form values
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        
        // Call DAO method
        CustomerDao dao = new CustomerDao();
        CustomerModel customer = dao.LoginCustomer(username);

        if (customer!=null) {
            // Login success → create session
            HttpSession session = request.getSession();
            session.setAttribute("customer", customer);

            response.sendRedirect("CustomerHome.jsp");
        } else {
            // Login failed
            response.sendRedirect("CustomerLogin.jsp");
        }

	

}
}
