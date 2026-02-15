package com.shop.servlet;

import com.shop.model.Product;
import com.shop.service.ProductCatalog;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!SessionUtils.requireAuthenticated(request, response)) {
            return;
        }

        String productIdRaw = request.getParameter("productId");
        int productId;
        try {
            productId = Integer.parseInt(productIdRaw);
        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Некорректный идентификатор товара");
            return;
        }

        Optional<Product> productOptional = ProductCatalog.findById(productId);
        if (!productOptional.isPresent()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Товар не найден");
            return;
        }

        HttpSession session = request.getSession(true);
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        cart.add(productOptional.get());
        session.setAttribute("cart", cart);

        response.sendRedirect(request.getContextPath() + "/catalog?cartAdded=1");
    }
}
