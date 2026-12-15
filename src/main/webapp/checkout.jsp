<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Checkout</title>
    <meta charset="UTF-8" />
</head>
<body>
    <h2>Checkout</h2>

    <c:if test="${not empty message}">
        <p>${message}</p>
    </c:if>

    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>

    <c:forEach items="${cart.all}" var="gymClass">
        <p>${gymClass.name} - ${gymClass.coach} - ${gymClass.schedule}</p>
    </c:forEach>

    <c:if test="${empty message and empty error}">
        <form action="${pageContext.request.contextPath}/checkout" method="POST">
            <button type="submit">Confirm</button>
        </form>
    </c:if>

    <p><a href="${pageContext.request.contextPath}/cart">Back to cart</a></p>
</body>
</html>