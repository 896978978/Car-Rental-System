package com.vcube.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vcube.model.ServiceModel;
import com.vcube.utility.DBConnection;

public class ServicesDao {
	public List<ServiceModel> getAllServices() {
		Connection con=null;
		String status="false";
		List<ServiceModel> list=new ArrayList<>();
		try {
			DBConnection db=new DBConnection();
			con=db.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from Services ");
			
           
           
            ResultSet rs= ps.executeQuery();
            while(rs.next()) {
            	ServiceModel service=new ServiceModel();
            	service.setServiceId(rs.getInt("service_id"));
                service.setServiceType(rs.getString("serviceType"));
                service.setServiceCost(rs.getDouble("serviceCost"));
                service.setServiceDuration(rs.getString("serviceDuration"));
                service.setCarAvailable(rs.getInt("carAvailable"));
                service.setDiscount(rs.getDouble("discount"));

                list.add(service);
}
}
		catch(Exception e){
			
		}
		return list;
		
	}

}
