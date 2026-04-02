<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Booking</title>
</head>
<body>
<h2>Add Booking</h2>

<form action="/save" method="post">

    Customer Name: <input type="text" name="customerName"><br><br>

    Destination: <input type="text" name="destination"><br><br>

    Travel Date: <input type="date" name="travelDate"><br><br>

    Package Price: <input type="number" name="packagePrice"><br><br>

    <button type="submit">Save</button>

</form>
</body>
</html>
