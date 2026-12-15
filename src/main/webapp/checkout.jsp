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

    <%-- Résumé + formulaire uniquement si le panier est valide --%>
    <c:if test="${empty message and empty error}">
        <table border="1">
            <tr><th>Class</th><th>Category</th><th>Price</th></tr>
            <c:forEach items="${cart.all}" var="gymClass">
                <tr>
                    <td>${gymClass.name}</td>
                    <td>${gymClass.category}</td>
                    <td>€${gymClass.price}</td>
                </tr>
            </c:forEach>
        </table>
        <p><strong>Total : €${cart.total}</strong></p>

        <c:if test="${not empty formError}">
            <p style="color:red">${formError}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/checkout" method="POST">
            <label>Name : <input type="text" name="memberName" required></label><br>
            <label>Email : <input type="email" name="memberEmail" required></label><br>
            <button type="submit">Confirm booking</button>
        </form>
    </c:if>

    <p><a href="${pageContext.request.contextPath}/cart">Back to cart</a></p>
</body>
</html>