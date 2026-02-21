<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
 <div class="container mt-5">
 <h2 class="text_center mb-4">Adim Login</h2>
 <form action="AdminLoginServlet" method="post" class="mx-auto" style="max-width:400px" >
   <div class="mb-3">
   <label for="username" class="form-label">Username</label>
     <input type="text" name="username" class="form-control" required> 
   </div>
   <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <button type="submit" class="btn btn-primary w-100">Login</button>
   
 </form>
 </div>

</body>
</html>