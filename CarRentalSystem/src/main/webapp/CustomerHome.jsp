<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.vcube.model.CustomerModel" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
   <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<title>AdminHome</title>
</head>
<body class="bg-light">
<div class="container mt-5">;
  
  <%
    CustomerModel customer =
        (CustomerModel) session.getAttribute("customer");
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
            <tr>
                <td><%= customer.getName() %></td>
                <td><%= customer.getEmail() %></td>
                <td><%= customer.getPhone() %></td>
                <td><%= customer.getUsername() %></td>
                <td><%= customer.getServiceType() %></td>
                <td><a href="EditCustomer.jsp?u=<%= customer.getUsername()%>">Edit</a> </td>
                <td><a href="DeleteServlet?u=<%= customer.getUsername()%>">Delete</a> </td>
            </tr>
           
        </tbody>
        </table>
        </div>
       

</body>
</html>