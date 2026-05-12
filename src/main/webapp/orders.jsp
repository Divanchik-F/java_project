<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>История заказов</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/header.jsp"/>
    <div class="container">
        <h1>История заказов</h1>
        
        <c:if test="${not empty orders}">
            <div class="orders-table-wrapper">
                <table class="orders-table">
                    <thead>
                        <tr>
                            <th>Номер заказа</th>
                            <th>Дата</th>
                            <th>Статус</th>
                            <th>Сумма</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="order" items="${orders}">
                            <tr>
                                <td>#${order.id}</td>
                                <td><fmt:formatDate value="${order.orderTime}" pattern="dd.MM.yyyy HH:mm"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${order.status == 'new'}">
                                            <span class="status-new">Новый</span>
                                        </c:when>
                                        <c:when test="${order.status == 'confirmed'}">
                                            <span class="status-confirmed">Подтверждён</span>
                                        </c:when>
                                        <c:when test="${order.status == 'cancalled'}">
                                            <span class="status-cancelled">Отменён</span>
                                        </c:when>
                                        <c:when test="${order.status == 'ready'}">
                                            <span class="status-ready">Готов к выдаче</span>
                                        </c:when>
                                        <c:when test="${order.status == 'completed'}">
                                            <span class="status-completed">Выполнен</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-unknown">${order.status}</span>
                                        </c:otherwise>
                                    </c:choose>
                                 </td>
                                <td>${order.total} руб.</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
        
        <c:if test="${empty orders}">
            <div class="empty-orders">
                <p>Нет заказов</p>
                <a href="${pageContext.request.contextPath}/products" class="btn-continue">Перейти к покупкам</a>
            </div>
        </c:if>
    </div>
    <jsp:include page="/WEB-INF/views/footer.jsp"/>
</body>
</html>