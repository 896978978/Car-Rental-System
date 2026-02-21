package com.vcube.model;

public class CustomerModel {
	private String name;
    private String email;
    private String phone;
    private String username;
    private String password;
    private String serviceType;

    public CustomerModel(String name, String email, String phone, String username, String password, String serviceType) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.username = username;
        this.password = password;
        this.serviceType = serviceType;
    }

    public CustomerModel() {}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getServiceType() {
		return serviceType;
	}


	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public String toString() {
		return  "name=" + name + "email=" + email +
	               " phone=" + phone + ", username=" + username + ", serviceType=" + serviceType ;
	    }

    }


