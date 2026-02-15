<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String contextPath = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Богдан Маркет | Вход</title>
    <link rel="stylesheet" href="<%= contextPath %>/assets/styles.css">
</head>
<body>
<main class="shell login-layout">
    <section class="hero compact">
        <span class="hero-label">Авторизация</span>
        <h1>Вход в Богдан Маркет</h1>
        <p>Войди в аккаунт, чтобы покупать товары и управлять корзиной.</p>
    </section>

    <% if (request.getAttribute("error") != null) { %>
    <div class="notice error"><%= request.getAttribute("error") %></div>
    <% } %>

    <section class="card form-card">
        <form action="<%= contextPath %>/login" method="post" accept-charset="UTF-8" class="form-grid">
            <label>
                Логин
                <input type="text" name="username" required>
            </label>
            <label>
                Пароль
                <input type="password" name="password" required>
            </label>
            <button class="btn btn-primary" type="submit">Войти</button>
        </form>
    </section>

    <section class="card creds">
        <p><strong>Админ:</strong> admin / admin123</p>
        <p><strong>Пользователь:</strong> user / user123</p>
        <a class="btn btn-ghost" href="<%= contextPath %>/catalog">Назад в каталог</a>
    </section>
</main>
</body>
</html>
