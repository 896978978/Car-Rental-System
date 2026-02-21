package com.vcube.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.vcube.model.CustomerModel;

import com.vcube.utility.DBConnection;

public interface CustomerDaoi {
	public String registerCustomer(CustomerModel customer);
	public List<CustomerModel> getAllCustomers();
	public CustomerModel getStudentByUserName(String usrname);
	public String update(CustomerModel cd);
	public String delete(String username);
	public 	CustomerModel LoginCustomer(String username);
	}
