<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <head>
        <title>Cart</title>
        <meta charset="UTF-8" />
    </head>
    <body>
        <h2>Your cart</h2>
        <c:choose>
        <c:when test="${empty cart.all}">
            <p>You have no bookings yet.</p>
        </c:when>
        <c:otherwise>
        <c:forEach items="${cart.all}" var="gymClass">
            <p>${gymClass.name} - ${gymClass.coach} - ${gymClass.schedule}</p>
            <form action="${pageContext.request.contextPath}/cancel" method="POST">
                <input type="hidden" name="classeId" value="${gymClass.id}"/>
                <button type="submit">Cancel</button>
            </form>
        </c:forEach>
        </c:otherwise>
    </c:choose>
    <p><a href="${pageContext.request.contextPath}/checkout">Checkout</a></p>
    </body>


</html>