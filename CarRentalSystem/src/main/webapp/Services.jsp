<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.vcube.model.ServiceModel" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Services Page</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
  <h2 class="mb-4">Available Services</h2>

  <%
    List<ServiceModel> list = (List<ServiceModel>) request.getAttribute("service");
   
  %>

  <table class="table table-bordered table-striped table-hover">
    <thead class="table-dark">
      <tr>
        <th>Service ID</th>
        <th>Service Type</th>
        <th>Cost</th>
        <th>Duration</th>
        <th>Cars Available</th>
        <th>Discount (%)</th>
      </tr>
    </thead>
    <tbody>
      <%
        for (ServiceModel s : list) {
      %>
      <tr>
        <td><%= s.getServiceId() %></td>
        <td><%= s.getServiceType() %></td>
        <td><%= s.getServiceCost() %></td>
        <td><%= s.getServiceDuration() %></td>
        <td><%= s.getCarAvailable() %></td>
        <td><%= s.getDiscount() %></td>
      </tr>
      <%
        }
      %>
    </tbody>
  </table>

  
</div>

</body>
</html>