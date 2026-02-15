<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="com.shop.model.Product" %>
<%@ page import="com.shop.model.UserSession" %>
<%
    String contextPath = request.getContextPath();
    UserSession user = (UserSession) session.getAttribute("user");
    List<Product> cart = (List<Product>) request.getAttribute("cart");
    Double total = (Double) request.getAttribute("total");
    NumberFormat rubFormat = NumberFormat.getNumberInstance(new Locale("ru", "RU"));
    rubFormat.setMinimumFractionDigits(2);
    rubFormat.setMaximumFractionDigits(2);
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Богдан Маркет | Корзина</title>
    <link rel="stylesheet" href="<%= contextPath %>/assets/styles.css">
</head>
<body>
<header class="shell topbar">
    <a class="brand" href="<%= contextPath %>/catalog">
        <img class="brand-logo" src="<%= contextPath %>/assets/images/logo-bogdan-market.png" alt="Богдан Маркет">
    </a>
    <nav class="nav-links">
        <a href="<%= contextPath %>/catalog">Каталог</a>
        <% if (user != null && user.isAdmin()) { %>
        <a href="<%= contextPath %>/add-product">Добавить товар</a>
        <% } %>
    </nav>
    <div class="auth-box">
        <span class="badge">
            <%= user.getUsername() %> (<%= user.isAdmin() ? "Админ" : "Пользователь" %>)
        </span>
        <form action="<%= contextPath %>/logout" method="post">
            <button class="btn btn-ghost" type="submit">Выйти</button>
        </form>
    </div>
</header>

<main class="shell">
    <section class="hero compact">
        <span class="hero-label">Личный раздел</span>
        <h1>Твоя корзина</h1>
        <p>Все выбранные товары собраны здесь. Можно быстро перейти обратно в каталог.</p>
    </section>

    <section class="card">
        <% if (cart == null || cart.isEmpty()) { %>
        <div class="empty-state">
            <p class="muted">Корзина пока пустая. Добавь товары из каталога.</p>
            <a class="btn btn-primary" href="<%= contextPath %>/catalog">Открыть каталог</a>
        </div>
        <% } else { %>
        <div class="cart-list">
            <% for (Product product : cart) { %>
            <article class="cart-row">
                <div>
                    <h3><%= product.getName() %></h3>
                    <p class="muted"><%= product.getDescription() %></p>
                </div>
                <strong><%= rubFormat.format(product.getPrice()) %> ₽</strong>
            </article>
            <% } %>
        </div>
        <hr>
        <p class="cart-total">Итого: <%= rubFormat.format(total == null ? 0 : total) %> ₽</p>
        <% } %>
    </section>
</main>
</body>
</html>
