<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<title>Customer Login</title>
</head>

<body class="bg-light">

    <div class="container mt-5">
        <h2 class="text-center mb-4">Customer Login</h2>

        <!-- Login Form -->
        <form action="CustomerLoginServlet" method="post" 
              class="mx-auto shadow p-4 bg-white rounded" style="max-width: 400px;">
            
            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" name="username" id="username" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" name="password" id="password" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary w-100">Login</button>

            
        </form>
    </div>


</body>
</html>