<%--
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Корзина</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
    <div class="container">
        <div class="cart-header">
            <h1>Корзина</h1>
            <div class="cart-badge">
                <c:if test="${not empty cartItems}">
                    <span class="item-count">Количество позиций: ${cartItems.size()}</span>
                </c:if>
            </div>
        </div>

        <!-- Блок ошибок -->
        <c:if test="${not empty param.error}">
            <div class="error-message">
                <c:choose>
                    <c:when test="${param.error == 'empty'}">
                        ⚠️ Пустая корзина
                    </c:when>
                    <c:otherwise>
                        ❌ Произошла ошибка при выполнении операции
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <c:if test="${not empty cartItems}">
            <div class="cart-table-wrapper">
                <table class="cart-table">
                    <thead>
                        <tr>
                            <th>Товар</th>
                            <th>Цена</th>
                            <th>Количество</th>
                            <th>Сумма</th>
                            <th>Действия</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="item" items="${cartItems}">
                            <tr>
                                <td class="product-name">
                                    <strong>${item.product.name}</strong>
                                </td>
                                <td class="price">${item.product.price} ₽</td>
                                <td class="quantity">
                                    <span class="quantity-badge">${item.quantity}</span>
                                </td>
                                <td class="total-price">${item.product.price * item.quantity} ₽</td>
                                <td class="actions">
                                    <form action="${pageContext.request.contextPath}/cart/remove" method="post" class="inline-form">
                                        <input type="hidden" name="productId" value="${item.productId}">
                                        <button type="submit" class="btn-remove">🗑️ Удалить</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <div class="cart-summary">
                <div class="summary-card">
                    <div class="summary-row">
                        <span class="summary-label">Общая сумма:</span>
                        <span class="summary-value">${total} ₽</span>
                    </div>
                    <form action="${pageContext.request.contextPath}/order/create" method="post" class="order-form">
                        <button type="submit" class="btn-checkout">Оформить заказ</button>
                    </form>
                </div>
            </div>
        </c:if>

        <c:if test="${empty cartItems}">
            <div class="empty-cart">
                <div class="empty-cart-icon">🛒</div>
                <p>Корзина пуста</p>
                <a href="${pageContext.request.contextPath}/products" class="btn-continue">Продолжить покупки</a>
            </div>
        </c:if>
    </div>
    <jsp:include page="/WEB-INF/views/footer.jsp"/>
</body>
</html>
