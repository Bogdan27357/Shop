package com.shop.service;

import com.shop.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public final class ProductCatalog {
    private static final List<Product> PRODUCTS = new ArrayList<>();
    private static final AtomicInteger ID_SEQUENCE = new AtomicInteger(1);
    private static final String DEFAULT_IMAGE = "/assets/images/default-card.png";

    static {
        addProduct("Механическая клавиатура", "Компактная 75% клавиатура с RGB-подсветкой", 8990.00, "/assets/images/keyboard.png");
        addProduct("Беспроводная мышь", "Эргономичная форма и бесшумные клики", 3950.00, "/assets/images/mouse.png");
        addProduct("USB-C хаб 7-в-1", "Универсальный адаптер для ноутбуков и планшетов", 5400.00, "/assets/images/hub.png");
        addProduct("Игровая гарнитура", "Объемный звук и мягкие амбушюры", 7290.00, "/assets/images/headset.png");
        addProduct("27\" 2K монитор", "Четкая IPS-матрица 165 Гц", 24990.00, "/assets/images/monitor.png");
        addProduct("Веб-камера Full HD", "Автофокус и шумоподавление микрофона", 4690.00, "/assets/images/camera.png");
        addProduct("Ноутбук Pro 14", "Мощный ультрабук для работы и учебы", 98990.00, "/assets/images/laptop.png");
        addProduct("Смартфон X10", "AMOLED-экран и быстрая зарядка 67W", 45990.00, "/assets/images/phone.png");
        addProduct("Умные часы Active", "Отслеживание активности и сна", 12990.00, "/assets/images/watch.png");
        addProduct("Портативная колонка", "Глубокий бас и защита IP67", 6990.00, "/assets/images/speaker.png");
        addProduct("SSD NVMe 1TB", "Высокая скорость чтения до 7000 МБ/с", 8490.00, "/assets/images/ssd.png");
        addProduct("Графический планшет", "8192 уровня нажатия для дизайна", 15990.00, "/assets/images/tablet.png");
    }

    private ProductCatalog() {
    }

    public static synchronized List<Product> getAllProducts() {
        return new ArrayList<>(PRODUCTS);
    }

    public static synchronized Product addProduct(String name, String description, double price) {
        return addProduct(name, description, price, DEFAULT_IMAGE);
    }

    public static synchronized Product addProduct(String name, String description, double price, String imagePath) {
        Product product = new Product(ID_SEQUENCE.getAndIncrement(), name, description, price, imagePath);
        PRODUCTS.add(product);
        return product;
    }

    public static synchronized Optional<Product> findById(int id) {
        return PRODUCTS.stream().filter(product -> product.getId() == id).findFirst();
    }

    public static synchronized boolean updateProductImage(int id, String imagePath) {
        for (int i = 0; i < PRODUCTS.size(); i++) {
            Product current = PRODUCTS.get(i);
            if (current.getId() == id) {
                Product updated = new Product(
                        current.getId(),
                        current.getName(),
                        current.getDescription(),
                        current.getPrice(),
                        imagePath
                );
                PRODUCTS.set(i, updated);
                return true;
            }
        }
        return false;
    }
}
