<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>

<head>
    <title>Gym classes</title>
    <meta charset="UTF-8" />
</head>

<body>
    <h1>List of the classes</h1>
    <form action="store" method="post">
        <fieldset>
            <legend>Classes</legend>
            <table>
                <tr>
                    <th>Name</th>
                    <th>Coach</th>
                    <th>Schedule</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th>Available spots</th>
                    <th>Description</th>
                </tr>
                <c:forEach items="${requestScope.classes}" var="classe">
                    <tr>
                        <td>${classe.name}</td>
                        <td>${classe.coach}</td>
                        <td>${classe.schedule}</td>
                        <td>${classe.category}</td>
                        <td>${classe.price}</td>
                        <td>${classe.available_spots}</td>
                        <td>${classe.description}</td>
                    </tr>
                </c:forEach>
            </table>

        </fieldset>
        <input type="submit" value="Book" />
    </form>

</html>
