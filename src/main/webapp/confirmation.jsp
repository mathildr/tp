<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Confirmation</title>
    <meta charset="UTF-8" />
</head>
<body>
    <h2>Conformation of your bookings</h2>

    <c:forEach items="${cart.all}" var="gymClass">
            <p>${gymClass.name}, ${gymClass.category}, ${gymClass.price} euros</p>
    </c:forEach>
    <p style="font-weight: bold;">Total : ${cart.total} euros</p>

    <p><a href="${pageContext.request.contextPath}/catalog">Back to catalog</a></p>
</body>
</html>