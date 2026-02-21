<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.vcube.model.CustomerModel" %>
<%@ page import="com.vcube.dao.CustomerDao" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AdminHome</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<h1 class="text-center mb-4">Welcome to Admin : <%= session.getAttribute("un") %></h1>

<div class="container mt-5">
    <h2 class="text-center mb-4">All Registered Customers</h2>
    <%
        CustomerDao dao = new CustomerDao();
        List<CustomerModel> customers = dao.getAllCustomers();
    %>
    <table class="table table-bordered table-striped table-hover">
        <thead class="table-dark">
            <tr>
               
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Username</th>
                <th>Service Type</th>
                <th colspan=2>Action</th>
            </tr>
        </thead>
        <tbody>
            <%
                for(CustomerModel c : customers) {
            %>
            <tr>
                
                <td><%= c.getName() %></td>
                <td><%= c.getEmail() %></td>
                <td><%= c.getPhone() %></td>
                <td><%= c.getUsername() %></td>
                <td><%= c.getServiceType() %></td>
                <td><a href="EditCustomer.jsp?u=<%= c.getUsername()%>">Edit</a> </td>
                <td><a href="DeleteServlet?u=<%= c.getUsername()%>">Delete</a> </td>
            </tr>
            <%
                }
            %>
        </tbody>
    </table>
</div>
</body>
</html>