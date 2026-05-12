<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>${product.name}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
    <div class="container">
        <div class="product-detail">
            <h1>${product.name}</h1>
            
            <div class="product-detail-content">
                <div class="product-detail-info">
                    <p class="product-detail-description">${product.description}</p>
                    <p class="product-detail-price">Цена: ${product.price} руб.</p>
                    
                    <c:if test="${not empty sessionScope.user}">
                        <form action="${pageContext.request.contextPath}/cart/add" method="post" class="add-to-cart-form">
                            <input type="hidden" name="productId" value="${product.id}">
                            <div class="quantity-control">
                                <label for="quantity">Количество:</label>
                                <input type="number" id="quantity" name="quantity" value="1" min="1" class="quantity-input">
                            </div>
                            <button type="submit" class="cart-button">В корзину</button>
                        </form>
                    </c:if>
                    
                    <div class="back-link">
                        <a href="${pageContext.request.contextPath}/products" class="back-to-catalog">Вернуться к каталогу</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <jsp:include page="/WEB-INF/views/footer.jsp"/>
</body>
</html>