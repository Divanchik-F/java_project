<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Товары</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
    <div class="container">
        <h1>Товары</h1>
        
        <div class="categories-section">
            <h2>Категории</h2>
            <div class="category-links">
                <a href="${pageContext.request.contextPath}/products" class="category-link">Все товары</a>
                <c:forEach var="category" items="${categories}">
                    <a href="${pageContext.request.contextPath}/products/category?categoryId=${category.id}" class="category-link">${category.code}</a>
                </c:forEach>
            </div>
        </div>
        
        <div class="products-grid">
            <c:forEach var="product" items="${products}">
                <div class="product-card">
                    <h2>${product.name}</h2>
                    <p class="product-description">${product.description}</p>
                    <p class="product-price">Цена: ${product.price} руб.</p>
                    <div class="product-actions">
                        <a href="${pageContext.request.contextPath}/products/details?id=${product.id}" class="product-details-link">Подробнее</a>
                        <c:if test="${not empty sessionScope.user}">
                            <form action="${pageContext.request.contextPath}/cart/add" method="post" class="add-to-cart-form">
                                <input type="hidden" name="productId" value="${product.id}">
                                <div class="quantity-control">
                                    <label for="quantity-${product.id}">Количество:</label>
                                    <input type="number" id="quantity-${product.id}" name="quantity" value="1" min="1" class="quantity-input">
                                </div>
                                <button type="submit" class="cart-button">В корзину</button>
                            </form>
                        </c:if>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    <jsp:include page="/WEB-INF/views/footer.jsp"/>
</body>
</html>