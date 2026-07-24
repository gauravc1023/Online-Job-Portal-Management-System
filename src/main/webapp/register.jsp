<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>
<body>

<h1>Register Here</h1>
<form action="register" method="post" >
Name: <input type="text" name="name" placeholder="Enter Name" required><br><br>
Email: <input type="text" name="email" placeholder="Enter Email" required> <br><br>
Password: <input type="password" name="pass" placeholder="Create a Strong password" required><br><br>
Select Role: 
<select name="role" required>
<option>Select</option>
<option value="JOB_SEEKER">JOB SEEKER</option>>
<option value="RECRUITER">RECRUITER</option>>
</select><br><br>
<input type="submit" value="register">

</form>
</body>
</html>