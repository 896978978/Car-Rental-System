<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Car Rental System</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">Car Rental</a>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container text-center mt-5">
        <h1 class="mb-4">Welcome to Car Rental System</h1>
        <p class="lead mb-5">Choose your role to continue</p>

        <div class="row justify-content-center">
            <!-- Admin Card -->
            <div class="col-md-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">Admin</h5>
                        <p class="card-text">Manage cars, bookings, and customers.</p>
                        <a href="adminLogin.jsp" class="btn btn-primary">Go to Admin</a>
                    </div>
                </div>
            </div>

            <!-- Customer Card -->
            <div class="col-md-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">Customer</h5>
                        <p class="card-text">Browse cars and make bookings.</p>
                        <a href="CustomerRegistration.jsp" class="btn btn-success">Go to Customer</a>
                    </div>
                </div>
            </div>

            <!-- Services Card -->
            <div class="col-md-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">Services</h5>
                        <p class="card-text">View rental services and offers.</p>
                        <a href="ServicesServlet" class="btn btn-info">Go to Services</a>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-3 mt-5">
        <p>&copy; 2026 Car Rental System. All rights reserved.</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>