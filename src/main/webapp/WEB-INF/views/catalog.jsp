<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="com.shop.model.Product" %>
<%@ page import="com.shop.model.UserSession" %>
<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    UserSession user = (UserSession) session.getAttribute("user");
    String contextPath = request.getContextPath();
    NumberFormat rubFormat = NumberFormat.getNumberInstance(new Locale("ru", "RU"));
    rubFormat.setMinimumFractionDigits(2);
    rubFormat.setMaximumFractionDigits(2);
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Богдан Маркет | Каталог</title>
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
        <% if (user != null && user.isAdmin()) { %>
        <a href="<%= contextPath %>/add-product">Добавить товар</a>
        <% } %>
    </nav>
    <div class="auth-box">
        <% if (user == null) { %>
        <a class="btn btn-ghost" href="<%= contextPath %>/login">Войти</a>
        <% } else { %>
        <span class="badge">
            <%= user.getUsername() %> (<%= user.isAdmin() ? "Админ" : "Пользователь" %>)
        </span>
        <form action="<%= contextPath %>/logout" method="post">
            <button class="btn btn-ghost" type="submit">Выйти</button>
        </form>
        <% } %>
    </div>
</header>

<main class="shell">
    <section class="hero">
        <span class="hero-label">Новая коллекция</span>
        <h1>Техника, которая ускоряет день</h1>
        <p>Собрали подборку устройств для работы, учебы и развлечений. Выбирай лучшее под свой ритм.</p>
    </section>

    <% if ("1".equals(request.getParameter("added"))) { %>
    <div class="notice success">Товар успешно добавлен в каталог.</div>
    <% } %>
    <% if ("1".equals(request.getParameter("cartAdded"))) { %>
    <div class="notice success">Товар добавлен в корзину.</div>
    <% } %>
    <% if ("1".equals(request.getParameter("imageUpdated"))) { %>
    <div class="notice success">Фото товара обновлено.</div>
    <% } %>
    <% if ("1".equals(request.getParameter("imageUpdateError"))) { %>
    <div class="notice error">Не удалось обновить фото. Проверь файл и попробуй снова.</div>
    <% } %>

    <section class="section-head">
        <h2>Популярные товары</h2>
        <p>Расширенный каталог с изображениями и ценами в рублях</p>
    </section>

    <section class="grid products">
        <% if (products == null || products.isEmpty()) { %>
        <div class="card empty-state"><p>Каталог пока пуст.</p></div>
        <% } else { %>
        <% for (Product product : products) { %>
        <article class="card product-card">
            <img class="product-image" src="<%= contextPath + product.getImagePath() %>" alt="Изображение товара">
            <h3><%= product.getName() %></h3>
            <p class="muted"><%= product.getDescription() %></p>
            <div class="product-footer">
                <p class="price"><%= rubFormat.format(product.getPrice()) %> ₽</p>

                <% if (user != null) { %>
                <form action="<%= contextPath %>/add-to-cart" method="post">
                    <input type="hidden" name="productId" value="<%= product.getId() %>">
                    <button class="btn btn-primary" type="submit">В корзину</button>
                </form>
                <% } else { %>
                <a class="btn btn-ghost" href="<%= contextPath %>/login">Войти для покупки</a>
                <% } %>
            </div>

            <% if (user != null && user.isAdmin()) { %>
            <form class="admin-image-form" action="<%= contextPath %>/update-product-image" method="post" enctype="multipart/form-data">
                <input type="hidden" name="productId" value="<%= product.getId() %>">
                <input type="file" name="image" accept="image/png,image/jpeg,image/webp,image/gif" required>
                <button class="btn btn-ghost" type="submit">Обновить фото</button>
            </form>
            <% } %>
        </article>
        <% } %>
        <% } %>
    </section>
</main>
</body>
</html>
