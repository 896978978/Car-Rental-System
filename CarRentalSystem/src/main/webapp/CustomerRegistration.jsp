<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Registration</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <h2 class="text-center mb-4">Customer Registration</h2>
        <div class="text-center mb-3">
    <a href="CustomerLogin.jsp" class="text-primary">Login here</a>
 </div>
        
        <!-- Registration Form -->
        <form action="CustomerRegisterServlet" method="post" class="mx-auto shadow p-4 bg-white rounded" style="max-width: 500px;">
            
            <div class="mb-3">
                <label for="name" class="form-label">Full Name</label>
                <input type="text" name="name" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="email" class="form-label">Email Address</label>
                <input type="email" name="email" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="phone" class="form-label">Phone Number</label>
                <input type="text" name="phone" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" name="username" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <!-- New Service Type Field -->
 <div class="mb-3">
    <label for="serviceType" class="form-label">Type of Service</label>
    <select id="serviceType" name="serviceType" class="form-select" required>
        <option value="">-- Select Service --</option>
        <option value="Self-Drive">Self-Drive</option>
        <!-- Removed Chauffeur, added a new option -->
        <option value="Luxury Rental">Luxury Rental</option>
        <option value="Long-Term Lease">Long-Term Lease</option>
        <option value="Corporate Rental">Corporate Rental</option>
    </select>
</div>

            <button type="submit" class="btn btn-success w-100">Register</button>
        </form>
    </div>

  
</body>
</html>