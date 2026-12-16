<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>

<head>
    <title>Gym classes</title>
    <meta charset="UTF-8" />
</head>

<body>
    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>
    <h1>List of the classes</h1>
    
    <p><a href="${pageContext.request.contextPath}/cart">View what you booked</a></p>
    <p><a href="${pageContext.request.contextPath}/history">View your history</a></p>

    <c:forEach items="${requestScope.classes}" var="classe">
        <h2>${classe.name}</h2>
        <p>Coach : ${classe.coach}</p>
        <p>Schedule : ${classe.schedule}</p>
        <p>Category : ${classe.category}</p>
        <p>Availbale spot : ${classe.availableSpot}</p>
        <p>Description : ${classe.description}</p>
        <c:if test="${classe.availableSpot == 0}">
            <p>Full</p>
        </c:if>
            <form action="${pageContext.request.contextPath}/book" method="POST">
                <input type="hidden" name="classeId" value="${classe.id}"/>
                <button type="submit">Book</button>
            </form>
    </c:forEach>
</body>
</html>

