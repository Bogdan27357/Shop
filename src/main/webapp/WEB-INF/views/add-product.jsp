<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.shop.model.UserSession" %>
<%
    String contextPath = request.getContextPath();
    UserSession user = (UserSession) session.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Богдан Маркет | Добавить товар</title>
    <link rel="stylesheet" href="<%= contextPath %>/assets/styles.css">
</head>
<body>
<header class="shell topbar">
    <a class="brand" href="<%= contextPath %>/catalog">
        <img class="brand-logo" src="<%= contextPath %>/assets/images/logo-bogdan-market.png" alt="Богдан Маркет">
    </a>
    <nav class="nav-links">
        <a href="<%= contextPath %>/catalog">Каталог</a>
        <a href="<%= contextPath %>/cart">Корзина</a>
    </nav>
    <div class="auth-box">
        <span class="badge"><%= user.getUsername() %> (Админ)</span>
        <form action="<%= contextPath %>/logout" method="post">
            <button class="btn btn-ghost" type="submit">Выйти</button>
        </form>
    </div>
</header>

<main class="shell">
    <section class="hero compact">
        <span class="hero-label">Доступ только для администратора</span>
        <h1>Добавление товара в каталог</h1>
        <p>После сохранения новый товар появится в витрине с PNG-обложкой.</p>
    </section>

    <% if (request.getAttribute("error") != null) { %>
    <div class="notice error"><%= request.getAttribute("error") %></div>
    <% } %>

    <section class="card form-card">
        <form action="<%= contextPath %>/add-product" method="post" enctype="multipart/form-data" accept-charset="UTF-8" class="form-grid">
            <label>
                Название товара
                <input type="text" name="name" required>
            </label>

            <label>
                Описание
                <textarea name="description" rows="4" required></textarea>
            </label>

            <label>
                Цена (RUB)
                <input type="number" name="price" step="0.01" min="0.01" required>
            </label>

            <label>
                Фото товара (PNG/JPG/WEBP/GIF, до 5 МБ)
                <input type="file" name="image" accept="image/png,image/jpeg,image/webp,image/gif">
            </label>

            <div class="actions">
                <button class="btn btn-primary" type="submit">Сохранить товар</button>
                <a class="btn btn-ghost" href="<%= contextPath %>/catalog">Отмена</a>
            </div>
        </form>
    </section>
</main>
</body>
</html>
