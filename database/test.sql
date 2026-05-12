SELECT o.*, SUM(oi.quantity * oi.price) as total 
FROM online_shop.orders o LEFT JOIN online_shop.order_items oi ON o.id = oi.order_id 
GROUP BY o.id ORDER BY o.created_at DESC

