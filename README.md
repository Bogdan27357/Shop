# Shop (Tomcat Practice)

Учебный проект по заданию:
- добавление товаров через `AddProductServlet` только для роли `ADMIN`
- добавление товара в корзину через `AddToCartServlet` только для авторизованных пользователей
- отображение каталога и корзины на HTML/CSS страницах

## Структура

- `src/main/java/com/shop/servlet` — сервлеты
- `src/main/java/com/shop/service` — in-memory каталог товаров
- `src/main/java/com/shop/model` — модели
- `src/main/webapp/WEB-INF/views` — JSP страницы
- `src/main/webapp/assets/styles.css` — дизайн

## Демо пользователи

- `admin / admin123` (роль ADMIN)
- `user / user123` (роль USER)

## Локальный Maven в проекте

Maven добавлен локально в папку `tools/apache-maven-3.9.11`.

Используй:
- Windows: `.\mvnw.cmd -v`
- Linux/macOS: `./mvnw -v`

Сборка:
- `.\mvnw.cmd -DskipTests package`

## Как запустить в IntelliJ + Tomcat

1. Открой проект.
2. Убедись, что подключен JDK 21 (в `pom.xml` выставлен `release=21`).
3. Добавь `Tomcat Server` в Run Configuration.
4. В Deployment добавь артефакт `shop:war exploded`.
5. Запусти сервер и открой `/catalog`.
