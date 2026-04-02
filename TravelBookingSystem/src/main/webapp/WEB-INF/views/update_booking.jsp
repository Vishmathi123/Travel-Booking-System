<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Booking</title>
</head>
<body>
<h2>Update Booking</h2>

<form action="update" method="post">
<input type="hidden" name="bookingId" value="${booking.bookingId}">
Name: <input name="customerName" value="${booking.customerName}"><br>
Destination: <input name="destination" value="${booking.destination}"><br>
Date: <input type="date" name="traveldate"><br>
Price: <input name="packageprice" value="${booking.packageprice}"><br>
<input type="submit" value="Update">
</form>
</body>
</html>
