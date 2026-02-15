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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@WebServlet("/update-product-image")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 6 * 1024 * 1024
)
public class UpdateProductImageServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!SessionUtils.requireAdmin(request, response)) {
            return;
        }

        String productIdRaw = request.getParameter("productId");
        int productId;
        try {
            productId = Integer.parseInt(productIdRaw);
        } catch (NumberFormatException ex) {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdateError=1");
            return;
        }

        Part imagePart = request.getPart("image");
        if (imagePart == null || imagePart.getSize() == 0) {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdateError=1");
            return;
        }

        String contentType = imagePart.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdateError=1");
            return;
        }

        String extension = getExtension(getSubmittedFileName(imagePart));
        if (extension.isEmpty()) {
            extension = ".png";
        }

        String uploadDirRealPath = request.getServletContext().getRealPath("/assets/uploads");
        if (uploadDirRealPath == null) {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdateError=1");
            return;
        }

        Path uploadDir = Paths.get(uploadDirRealPath);
        Files.createDirectories(uploadDir);

        String fileName = "product-" + UUID.randomUUID() + extension;
        Path destination = uploadDir.resolve(fileName);
        Files.copy(imagePart.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        boolean updated = ProductCatalog.updateProductImage(productId, "/assets/uploads/" + fileName);
        if (updated) {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdated=1");
        } else {
            response.sendRedirect(request.getContextPath() + "/catalog?imageUpdateError=1");
        }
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
}
