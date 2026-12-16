<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Checkout</title>
    <meta charset="UTF-8" />
</head>
<body>
    <h2>Checkout</h2>

    <c:if test="${not empty noBooking}">
        <p>${noBooking}</p>
    </c:if>
    <c:if test="${not empty notPossible}">
        <p style="color:red">${notPossible}</p>
    </c:if>


    <c:if test="${empty noBooking and empty notPossible}">
        <c:forEach items="${cart.all}" var="gymClass">
                <p>${gymClass.name}, ${gymClass.category}, ${gymClass.price} euros</p>
        </c:forEach>
        <p style="font-weight: bold;">Total : ${cart.total} euros</p>

        <form action="${pageContext.request.contextPath}/checkout" method="POST">
            <label>Name : <input type="text" name="memberName" required></label><br>
            <label>Email : <input type="email" name="memberEmail" required></label><br>
            <button type="submit">Confirm booking</button>
        </form>
    </c:if>

    <p><a href="${pageContext.request.contextPath}/cart">Back to cart</a></p>
</body>
</html>