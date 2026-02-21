package com.vcube.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vcube.model.AdminModel;
import com.vcube.utility.DBConnection;

public class AdminDao implements AdminDaoi{
	Connection con=null;
	String status="failure";
	public String AdminLoginByUsername(AdminModel ad) {
		try {
			  DBConnection dbc =new DBConnection();
			  con=dbc.getConnection();
			  PreparedStatement ps=con.prepareStatement("select * from Admin where username=? and password=? ");
			  ps.setString(1, ad.getUsername());
			  ps.setString(2,ad.getPassword());
			   
			  ResultSet rs= ps.executeQuery();
			  //int count=0;
			  if(rs.next()) {
				  status="success";
			  }
			}
			catch(Exception e){
				System.out.println(e);
				
			}
		
		return status;
	}

}
