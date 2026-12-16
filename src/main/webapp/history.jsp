<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Booking History</title>
</head>
<body>
    <h2>Your Booking History</h2>

    <form action="${pageContext.request.contextPath}/history" method="GET">
        <label for="email">Email : </label>
        <input id="email" type="email" name="email" value="${email}" required>
        <button type="submit">Search</button>
    </form>

    <c:if test="${history}">
        <c:choose>
            <c:when test="${empty bookings}">
                <p>No booking found</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="booking" items="${bookings}">
                    <p style="font-weight: bold;"> Booking : </p>
                    <p> Id : ${booking.id} </p>
                    <p> Name : ${booking.memberName} </p>   
                     <p> Class : ${booking.className} </p>   
                     <p> Price : ${booking.price} </p>   
                      <p> Date : ${booking.bookingDate}</p>  
                </c:forEach>
                <p style="font-weight: bold;">Total amount : ${totalPrice} </p>
            </c:otherwise>
        </c:choose>
    </c:if>
    <p><a href="${pageContext.request.contextPath}/catalog">Back to catalog</a></p>
</body>
</html>
