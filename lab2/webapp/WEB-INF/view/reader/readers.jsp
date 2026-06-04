<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Управління Читачами Бібліотеки</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/bootstrap/css/style.css">
</head>
<body>

<h2>Управління Читачами Бібліотеки</h2>
<c:if test="${not empty errorMessage}">
    <span class="error-text">Помилка: <c:out value="${errorMessage}"/></span>
</c:if>

<div style="margin-bottom: 20px;">
    <a href="${pageContext.request.contextPath}/readers/addReader" class="btn btn-primary">Додати нового читача</a>
</div>
<div class="table-container">
    <table>
        <thead>
        <tr>
            <th><a href="${pageContext.request.contextPath}/readers?sortBy=id" style="color: white; text-decoration: none;">ID ↕</a></th>
            <th><a href="${pageContext.request.contextPath}/readers?sortBy=name" style="color: white; text-decoration: none;">Ім'я ↕</a></th>
            <th><a href="${pageContext.request.contextPath}/readers?sortBy=surname" style="color: white; text-decoration: none;">Прізвище ↕</a></th>
            <th><a href="${pageContext.request.contextPath}/readers?sortBy=email" style="color: white; text-decoration: none;">Email ↕</a></th>
            <th>Телефон</th>
            <th>Дії</th>
        </tr>
        </thead>
        <tbody>
        <c:choose>
            <c:when test="${not empty readers}">
                <c:forEach var="reader" items="${readers}">
                    <tr>
                        <td><c:out value="${reader.id}"/></td>
                        <td><c:out value="${reader.name}"/></td>
                        <td><c:out value="${reader.surname}"/></td>
                        <td><c:out value="${reader.email}"/></td>
                        <td><c:out value="${reader.phone}"/></td>
                        <td class="action-buttons">
                            <a href="${pageContext.request.contextPath}/readers/editReader?id=${reader.id}" class="btn btn-primary">Редагувати</a>
                            <a href="${pageContext.request.contextPath}/readers/delete?id=${reader.id}" class="btn btn-danger" onclick="return confirm('Ви впевнені, що хочете видалити цього читача?');">Видалити</a>
                        </td>
                    </tr>
                </c:forEach>
            </c:when>
            <c:otherwise>
                <tr>
                    <td colspan="6" style="text-align: center; color: gray; padding: 30px;">У базі поки що немає читачів. Додайте першого!</td>
                </tr>
            </c:otherwise>
        </c:choose>
        </tbody>
    </table>
</div>

</body>
</html>