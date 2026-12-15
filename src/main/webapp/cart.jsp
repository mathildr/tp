<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
    <head>
        <title>Cart</title>
        <meta charset="UTF-8" />
    </head>
    <body>
        <h2>Your booked classes</h2>
        <c:choose>
        <c:when test="${empty cart.all}">
            <p>You have no bookings yet.</p>
        </c:when>
        <c:otherwise>
        <c:forEach items="${cart.all}" var="gymClass">
            <p>${gymClass.name} - ${gymClass.coach} - ${gymClass.schedule}</p>
            <form action="${pageContext.request.contextPath}/cancel" method="POST">
                <input type="hidden" name="classeId" value="${classe.id}"/>
                <button type="submit">Cancel</button>
            </form>
        </c:forEach>
        </c:otherwise>
    </c:choose>
    </body>


</html>