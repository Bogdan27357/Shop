package com.shop.servlet;

import com.shop.service.ProductCatalog;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@WebServlet("/add-product")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 6 * 1024 * 1024
)
public class AddProductServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!SessionUtils.requireAdmin(request, response)) {
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!SessionUtils.requireAdmin(request, response)) {
            return;
        }

        String name = getFormField(request, "name");
        String description = getFormField(request, "description");
        String priceRaw = getFormField(request, "price");
        Part imagePart = request.getPart("image");

        if (isBlank(name) || isBlank(description)) {
            request.setAttribute("error", "Название и описание обязательны");
            request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceRaw);
        } catch (NumberFormatException ex) {
            request.setAttribute("error", "Цена должна быть числом");
            request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
            return;
        }

        if (price <= 0) {
            request.setAttribute("error", "Цена должна быть больше нуля");
            request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
            return;
        }

        String imagePath = null;
        if (imagePart != null && imagePart.getSize() > 0) {
            String contentType = imagePart.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                request.setAttribute("error", "Файл должен быть изображением");
                request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
                return;
            }

            String submittedName = getSubmittedFileName(imagePart);
            String extension = getExtension(submittedName);
            if (extension.isEmpty()) {
                extension = ".png";
            }

            String fileName = "product-" + UUID.randomUUID() + extension;
            String uploadDirRealPath = request.getServletContext().getRealPath("/assets/uploads");
            if (uploadDirRealPath == null) {
                request.setAttribute("error", "Не удалось подготовить каталог загрузки");
                request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
                return;
            }

            Path uploadDir = Paths.get(uploadDirRealPath);
            Files.createDirectories(uploadDir);
            Path destination = uploadDir.resolve(fileName);
            Files.copy(imagePart.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

            imagePath = "/assets/uploads/" + fileName;
        }

        if (imagePath == null) {
            ProductCatalog.addProduct(name.trim(), description.trim(), price);
        } else {
            ProductCatalog.addProduct(name.trim(), description.trim(), price, imagePath);
        }
        response.sendRedirect(request.getContextPath() + "/catalog?added=1");
    }

    private String getFormField(HttpServletRequest request, String fieldName) throws IOException, ServletException {
        Part part = request.getPart(fieldName);
        if (part != null) {
            byte[] bytes = part.getInputStream().readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8).trim();
        }
        String value = request.getParameter(fieldName);
        return value == null ? "" : value.trim();
    }

    private String getSubmittedFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        if (contentDisposition == null) {
            return "";
        }
        for (String token : contentDisposition.split(";")) {
            String trimmed = token.trim();
            if (trimmed.startsWith("filename=")) {
                String fileName = trimmed.substring("filename=".length()).trim();
                if (fileName.startsWith("\"") && fileName.endsWith("\"") && fileName.length() >= 2) {
                    fileName = fileName.substring(1, fileName.length() - 1);
                }
                int slashIndex = Math.max(fileName.lastIndexOf('/'), fileName.lastIndexOf('\\'));
                return slashIndex >= 0 ? fileName.substring(slashIndex + 1) : fileName;
            }
        }
        return "";
    }

    private String getExtension(String fileName) {
        if (fileName == null) {
            return "";
        }
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex == -1 || dotIndex == fileName.length() - 1) {
            return "";
        }
        String ext = fileName.substring(dotIndex).toLowerCase();
        return ext.matches("\\.(png|jpg|jpeg|webp|gif)") ? ext : "";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
