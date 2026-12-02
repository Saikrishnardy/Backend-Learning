
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Input Form</title>
</head>
<body>
    <h2>Enter Student Details</h2>
    <form action="addStudent" method="post">
        <label>Student ID:</label>
        <input type="number" name="id" required /><br><br>

        <label>Name:</label>
        <input type="text" name="name" required /><br><br>

        <label>Age:</label>
        <input type="number" name="age" required /><br><br>

        <input type="submit" value="Submit" />
    </form>
</body>
</html>
