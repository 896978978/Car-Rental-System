package com.vcube.dao;

import java.sql.Connection;
import java.util.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.vcube.model.CustomerModel;
import com.vcube.utility.DBConnection;

public class CustomerDao implements CustomerDaoi {

	@Override
	public String registerCustomer(CustomerModel cd) {
		 String status="false";
		Connection con=null;
		try {
			DBConnection db=new DBConnection();
			con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into Customer values(?,?,?,?,?,?)");
			ps.setString(1,cd.getName() );
			ps.setString(2, cd.getEmail());
            ps.setString(3, cd.getPhone());
            ps.setString(4, cd.getUsername());
            ps.setString(5, cd.getPassword()); 
            ps.setString(6, cd.getServiceType());
            int n = ps.executeUpdate();
            if (n > 0) {
            	System.out.println("success");
                status = "success";
            }

			
			
		}
		catch(Exception e){
			
		}
		return status;
	}

	@Override
	public 	CustomerModel LoginCustomer(String username) {
		CustomerModel c=new CustomerModel();
		 String status="false";
			Connection con=null;
			try {
				DBConnection db=new DBConnection();
				con=db.getConnection();
				PreparedStatement ps=con.prepareStatement("select * from Customer where username=? ");
				
	            ps.setString(1, username);
	     
	            ResultSet rs= ps.executeQuery();
	            if (rs.next()) {
	            	c.setName(rs.getString("name"));
	                c.setEmail(rs.getString("email"));
	                c.setPhone(rs.getString("phone"));
	                c.setUsername(rs.getString("username"));
	                c.setPassword(rs.getString("password")); 
	                c.setServiceType(rs.getString("serviceType"));
	            }

				
				
			}
			catch(Exception e){
				
			}
			return c;
			
		}

	@Override
	public List<CustomerModel> getAllCustomers() {
		Connection con=null;
		String status="false";
		List<CustomerModel> list=new ArrayList<>();
		try {
			DBConnection db=new DBConnection();
			con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from Customer ");
			
           
           
            ResultSet rs= ps.executeQuery();
            while(rs.next()) {
            	CustomerModel c=new CustomerModel();
            	c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));
                c.setUsername(rs.getString("username"));
                c.setPassword(rs.getString("password")); 
                c.setServiceType(rs.getString("serviceType"));
                list.add(c);
}

			
			
		}
		catch(Exception e){
			
		}
		return list;
		
	}
	public String update(CustomerModel cd) {
		Connection con=null;
		String status="failure";
		try{
			DBConnection dbc =new DBConnection();
		    con=dbc.getConnection();
		    PreparedStatement ps=con.prepareStatement("update Customer set name=?,email=?,phone=?,password=?,serviceType=? where username=?");
		    ps.setString(1, cd.getName());
	        ps.setString(2, cd.getEmail());
	        ps.setString(3, cd.getPhone());
	        ps.setString(4, cd.getPassword());
	        ps.setString(5, cd.getServiceType());
	        ps.setString(6, cd.getUsername());

		    int n=ps.executeUpdate();
		    if(n>0) {
		    	status="success";
		    }
		    
		    
		    
		}
		catch(Exception e){
			System.out.println(e);
			
		}
		
		
		return status;
	}

	@Override
	public CustomerModel getStudentByUserName(String username) {
		   Connection con=null;
		
	    	CustomerModel s=new CustomerModel();
			try{
				DBConnection dbc =new DBConnection();
			    con=dbc.getConnection();
			    PreparedStatement ps=con.prepareStatement("select *from Customer where username=?");
			    ps.setString(1, username);
			    ResultSet rs=ps.executeQuery();
			    if(rs.next()) {
		            s.setName(rs.getString("name"));
		            s.setEmail(rs.getString("email"));
			    	s.setPhone(rs.getString("phone"));
			      	s.setUsername(rs.getString("username"));
			      	s.setPassword(rs.getString("password"));
			      	s.setServiceType(rs.getString("serviceType"));
			    }
			}
			catch(Exception e){
				System.out.println(e);
				
			}
			
			
			return s;
		
}

	@Override
	public String delete(String username) {
		Connection con=null;
		String status="false";
		try {
			DBConnection db=new DBConnection();
			con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("delete  from Customer where username=? ");
			ps.setString(1, username);
            int n= ps.executeUpdate();
            if(n>0) {
            	status="true";
            }
			
			
		}
		catch(Exception e){
			System.out.println(e);
			
		}
		return status;
	}

	
	
		
		
	}
	
		
		
		
	


