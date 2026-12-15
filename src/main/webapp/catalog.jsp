<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>

<head>
    <title>Gym classes</title>
    <meta charset="UTF-8" />
</head>

<body>
    <c:if test="${not empty error}">
        <p>${error}</p>
    </c:if>
    <h1>List of the classes</h1>
    <form action="${pageContext.request.contextPath}/cart" method="GET">
                <button type="submit">See your bookings</button>
    </form>
    <p><a href="${pageContext.request.contextPath}/history">View your history</a></p>
    <c:forEach items="${requestScope.classes}" var="classe">
        <h2>${classe.name}</h2>
        <p>Coach : ${classe.coach}</p>
        <p>Schedule : ${classe.schedule}</p>
        <p>Category : ${classe.category}</p>
        <p>Availbale spot : ${classe.availableSpot}</p>
        <p>Description : ${classe.description}</p>
        <c:choose>
        <c:when test="${classe.availableSpot > 0}">
            <form action="${pageContext.request.contextPath}/book" method="POST">
                <input type="hidden" name="classeId" value="${classe.id}"/>
                <button type="submit">Book</button>
            </form>
        </c:when>
        <c:otherwise>Full</c:otherwise>
    </c:choose>
    </c:forEach>
</body>
</html>

