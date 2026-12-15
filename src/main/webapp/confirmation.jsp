<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Confirmation</title>
    <meta charset="UTF-8" />
</head>
<body>
    <h2>Booking confirmed</h2>
    <p>Thank you ${memberName}!</p>

    <table border="1">
        <tr><th>Booking id</th><th>Class</th><th>Price</th></tr>
        <c:forEach items="${bookings}" var="booking">
            <tr>
                <td>${booking.id}</td>
                <td>${booking.className}</td>
                <td>€${booking.price}</td>
            </tr>
        </c:forEach>
    </table>
    <p><strong>Total : €${total}</strong></p>

    <p><a href="${pageContext.request.contextPath}/catalog">Back to catalog</a></p>
</body>
</html>