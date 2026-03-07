<%--
  Created by IntelliJ IDEA.
  User: acer
  Date: 28-02-2026
  Time: 14:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
</head>
<body>

<h2>Student Registration Form</h2>

<form action="/register" method="post">

    <label>Name:</label>
    <input type="text" name="name" required/>
    <br><br>

    <label>Email:</label>
    <input type="email" name="email" required/>
    <br><br>

    <label>Course:</label>
    <input type="text" name="course" required/>
    <br><br>

    <label>Age:</label>
    <input type="number" name="age" required/>
    <br><br>

    <button type="submit">Register</button>

</form>

<br>
<a href="/students">View All Students</a>

</body>
</html>