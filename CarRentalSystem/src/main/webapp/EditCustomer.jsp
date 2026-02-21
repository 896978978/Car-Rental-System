<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.vcube.model.CustomerModel,com.vcube.dao.CustomerDao"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Customer</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<%
    CustomerModel s = null;
    CustomerDao sd = new CustomerDao();
    s = sd.getStudentByUserName(request.getParameter("u"));
%>

<div class="container mt-5">
    <div class="card shadow">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Edit Customer Details</h4>
        </div>
        <div class="card-body">
            <form name="EditStudent" method="post" action="EditCustomerServlet">

                <div class="mb-3">
                    <label for="name" class="form-label">Name</label>
                    <input type="text" name="name" id="name" class="form-control" value="<%=s.getName()%>">
                </div>

                <div class="mb-3">
                    <label for="email" class="form-label">Email</label>
                    <input type="text" name="email" id="email" class="form-control" value="<%=s.getEmail()%>">
                </div>

                <div class="mb-3">
                    <label for="phone" class="form-label">Phone</label>
                    <input type="text" name="phone" id="phone" class="form-control" value="<%=s.getPhone()%>">
                </div>

                <div class="mb-3">
                    <label for="password" class="form-label">Password</label>
                    <input type="text" name="password" id="password" class="form-control" value="<%=s.getPassword()%>">
                </div>

                <div class="mb-3">
                    <label for="username" class="form-label">Username:User Name Cant Be Changed</label>
                    <input type="text" name="username" id="username" class="form-control" value="<%=s.getUsername()%>" readonly>
                </div>

                <div class="mb-3">
                    <label for="servicetype" class="form-label">Service Type</label>
                    <input type="text" name="servicetype" id="servicetype" class="form-control" value="<%=s.getServiceType()%>" >
                </div>

                <button type="submit" class="btn btn-success w-100">Update</button>
            </form>
        </div>
    </div>
</div>

</body>
</html>