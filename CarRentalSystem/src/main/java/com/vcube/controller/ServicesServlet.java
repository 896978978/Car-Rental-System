package com.vcube.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.vcube.dao.ServicesDao;
import com.vcube.model.ServiceModel;

@WebServlet("/ServicesServlet")
public class ServicesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServicesDao dao = new ServicesDao();
		List<ServiceModel> services=dao.getAllServices();
		request.setAttribute("service", services);
		RequestDispatcher rd =
	            request.getRequestDispatcher("Services.jsp");
	        rd.forward(request, response);
	}

}
