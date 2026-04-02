<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Bookings</title>
</head>
<body>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Destination</th><th>Date</th><th>Price</th><th>Action</th></tr>
<c:forEach var="b" items="${list}">
<tr>
<td>${b.bookingId}</td>
<td>${b.customerName}</td>
<td>${b.destination}</td>
<td>${b.travelDate}</td>
<td>${b.packagePrice}</td>
<td>
<a href="edit/${b.bookingId}">Edit</a>
<a href="delete/${b.bookingId}">Delete</a>
</td>
</tr>
</c:forEach>
</table>
</body>
</html>
