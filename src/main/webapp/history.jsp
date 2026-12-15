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

    <c:if test="${searched}">
        <c:choose>
            <c:when test="${empty bookings}">
                <p>No booking found</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="booking" items="${bookings}">
                    <p>
                        Id : ${booking.id} |
                        Name : ${booking.memberName} |
                        Class : ${booking.className} |
                        Price : ${booking.price} |
                        Date : ${booking.bookingDate}
                    </p>
                </c:forEach>
                <p>Total amount : ${totalPrice}</p>
            </c:otherwise>
        </c:choose>
    </c:if>
</body>
</html>
