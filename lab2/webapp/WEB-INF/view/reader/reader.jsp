<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Дані Читача</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/bootstrap/css/style.css">
</head>
<body>

<h2>
    <c:choose>
        <c:when test="${not empty reader and not empty reader.id and reader.id > 0}">
            Редагування читача: <c:out value="${reader.name}"/> <c:out value="${reader.surname}"/>
        </c:when>
        <c:otherwise>
            Реєстрація нового читача
        </c:otherwise>
    </c:choose>
</h2>

<c:if test="${not empty errorMessage}">
    <div class="error-box" style="color: red; margin-bottom: 15px;">
        <strong>Помилка:</strong> <c:out value="${errorMessage}"/>
    </div>
</c:if>

<c:set var="actionUrl" value="${pageContext.request.contextPath}/readers/addReader"/>
<c:if test="${not empty reader and not empty reader.id and reader.id > 0}">
    <c:set var="actionUrl" value="${pageContext.request.contextPath}/readers/editReader"/>
</c:if>

<form action="${actionUrl}" method="post">

    <c:if test="${not empty reader and not empty reader.id and reader.id > 0}">
        <input type="hidden" name="id" value="<c:out value='${reader.id}'/>" />
    </c:if>

    <div class="form-group">
        <label>Ім'я:</label>
        <input type="text" name="name" value="<c:out value='${reader.name}'/>" required />
        <c:if test="${not empty errors and not empty errors.messages['name']}">
            <span class="error-text"><c:out value="${errors.messages['name']}"/></span>
        </c:if>
    </div>

    <div class="form-group">
        <label>Прізвище:</label>
        <input type="text" name="surname" value="<c:out value='${reader.surname}'/>" required />
        <c:if test="${not empty errors and not empty errors.messages['surname']}">
            <span class="error-text"><c:out value="${errors.messages['surname']}"/></span>
        </c:if>
    </div>

    <div class="form-group">
        <label>Електронна пошта (Email):</label>
        <input type="email" name="email" value="<c:out value='${reader.email}'/>" required />
        <c:if test="${not empty errors and not empty errors.messages['email']}">
            <span class="error-text"><c:out value="${errors.messages['email']}"/></span>
        </c:if>
    </div>

    <div class="form-group">
        <label>Номер телефону:</label>
        <input type="text" name="phone" value="<c:out value='${reader.phone}'/>" />
    </div>

    <div class="form-group">
        <label>Дата народження:</label>
        <input type="date" name="birthday_date" value="<c:out value='${reader.birthdayDate}'/>" required />
        <c:if test="${not empty errors and not empty errors.messages['birthday_date']}">
            <span class="error-text"><c:out value="${errors.messages['birthday_date']}"/></span>
        </c:if>
    </div>

    <div class="form-group">
        <label for="book">Обрана книга (Допоміжна сутність):</label>
        <select id="book" name="bookId" style="width: 100%; padding: 10px 12px; border: 1px solid #ced4da; border-radius: 4px; font-size: 14px;">
            <option value="">-- Оберіть книгу --</option>
            <c:forEach var="book" items="${books}">
                <option value="${book.id}">
                    Назва: "${book.name}" | Автор: ${book.author} | Видавництво: ${book.publishingHouse} | Стор.: ${book.pages} | Рік: ${book.yearPublishing}
                </option>
            </c:forEach>
        </select>
        <small style="color: #6c757d; margin-top: 5px; display: block;">
            * Повна інформація про додаткову сутність згідно з вимогою №7
        </small>
    </div>

    <div class="form-group">
        <button type="submit" class="btn btn-primary">Зберегти дані</button>
        <a href="${pageContext.request.contextPath}/readers" class="btn btn-cancel">Скасувати</a>
    </div>

</form>

</body>
</html>