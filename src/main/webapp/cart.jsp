<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <head>
        <title>Cart</title>
        <meta charset="UTF-8" />
    </head>
    <body>
        <h2>Your cart</h2>

        <c:if test="${empty cart.all}">
            <p>You have no bookings yet.</p>
        </c:if>

        <c:if test="${not empty cart}">
        <c:forEach items="${cart.all}" var="gymClass">
            <form action="${pageContext.request.contextPath}/cancel" method="POST">
                <span>${gymClass.name} - ${gymClass.coach} - ${gymClass.schedule}</span>
                <input type="hidden" name="classeId" value="${gymClass.id}"/>
                <button type="submit">Cancel</button>
            </form>
        </c:forEach>
        </c:if>

    <p><a href="${pageContext.request.contextPath}/checkout">Checkout</a></p>
    <p><a href="${pageContext.request.contextPath}/catalog">Back to the Catalog</a></p>
    </body>


</html>