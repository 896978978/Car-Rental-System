package com.vcube.model;

public class ServiceModel {
	private int serviceId;          
    private String serviceType;     
    private double serviceCost;    
    private String serviceDuration; 
    private int carAvailable;       
    private double discount;
    public ServiceModel(int serviceId, String serviceType, double serviceCost, 
            String serviceDuration, int carAvailable, double discount) {
  this.serviceId = serviceId;
  this.serviceType = serviceType;
  this.serviceCost = serviceCost;
 this.serviceDuration = serviceDuration;
 this.carAvailable = carAvailable;
  this.discount = discount;
}
   public ServiceModel(){};
	public int getServiceId() {
		return serviceId;
	}
	public void setServiceId(int serviceId) {
		this.serviceId = serviceId;
	}
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public double getServiceCost() {
		return serviceCost;
	}
	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}
	public String getServiceDuration() {
		return serviceDuration;
	}
	public void setServiceDuration(String serviceDuration) {
		this.serviceDuration = serviceDuration;
	}
	public int getCarAvailable() {
		return carAvailable;
	}
	public void setCarAvailable(int carAvailable) {
		this.carAvailable = carAvailable;
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}        
	
	@Override
    public String toString() {
        return "ServiceModel [serviceId=" + serviceId + ", serviceType=" + serviceType 
                + ", serviceCost=" + serviceCost + ", serviceDuration=" + serviceDuration 
                + ", carAvailable=" + carAvailable + ", discount=" + discount + "]";
    }


}
