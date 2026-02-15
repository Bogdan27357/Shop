package com.shop.servlet;

import com.shop.model.UserSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public final class SessionUtils {
    private SessionUtils() {
    }

    public static UserSession getUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (UserSession) session.getAttribute("user");
    }

    public static boolean requireAuthenticated(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (getUser(request) == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        return true;
    }

    public static boolean requireAdmin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        UserSession user = getUser(request);
        if (user == null || !user.isAdmin()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Доступ запрещен");
            return false;
        }
        return true;
    }
}
