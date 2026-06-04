<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="uk">
<head>
    <title>Помилка 404 - Сторінку не знайдено</title>
    <jsp:include page="/WEB-INF/view/header.jsp" />

    <style>
        .error-container {
            margin-top: 100px;
            text-align: center;
        }
        .error-code {
            font-size: 100px;
            font-weight: bold;
            color: #dc3545;
        }
    </style>
</head>
<body>

<div class="container error-container">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="error-code">404</div>
            <h2 class="mb-4">Ой! Сторінку не знайдено</h2>
            <p class="lead mb-4">
                Схоже, ви перейшли за неправильним посиланням, або сторінка була переміщена чи видалена.
            </p>
            <a href="${pageContext.request.contextPath}/" class="btn btn-primary btn-lg">
                Повернутися на головну
            </a>
        </div>
    </div>
</div>

</body>
</html>