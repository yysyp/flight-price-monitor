package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.model.OrderItem;
import com.example.demo.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 订单服务
 */
@Service
public class OrderService {

    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final Map<Long, List<OrderItem>> orderItems = new ConcurrentHashMap<>();
    private final AtomicLong orderIdGenerator = new AtomicLong(1000);
    private final AtomicLong orderItemIdGenerator = new AtomicLong(1);
    private final Random random = new Random();

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ProductService productService;

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public Order getOrderById(Long id) {
        return orders.get(id);
    }

    public Order getOrderWithItems(Long id) {
        Order order = orders.get(id);
        if (order != null) {
            order.setItems(orderItems.getOrDefault(id, Collections.emptyList()));
        }
        return order;
    }

    public Order createOrder(Long customerId, List<OrderItem> items) {
        // 验证客户是否存在
        var customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            throw new RuntimeException("客户不存在");
        }

        // 检查库存
        for (OrderItem item : items) {
            if (!productService.checkStock(item.getProductId(), item.getQuantity())) {
                throw new RuntimeException("商品库存不足: " + item.getProductName());
            }
        }

        // 扣减库存
        for (OrderItem item : items) {
            productService.reduceStock(item.getProductId(), item.getQuantity());
        }

        // 创建订单
        Long orderId = orderIdGenerator.getAndIncrement();
        String orderNumber = "ORD" + System.currentTimeMillis() + random.nextInt(1000);

        // 计算总金额
        BigDecimal totalAmount = items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order(orderNumber, customerId, customer.getName(), totalAmount);
        order.setId(orderId);
        orders.put(orderId, order);

        // 保存订单项
        List<OrderItem> savedItems = new ArrayList<>();
        for (OrderItem item : items) {
            Long itemId = orderItemIdGenerator.getAndIncrement();
            item.setId(itemId);
            item.setOrderId(orderId);
            savedItems.add(item);
        }
        orderItems.put(orderId, savedItems);

        return order;
    }

    public Order updateOrderStatus(Long id, String status) {
        Order order = orders.get(id);
        if (order == null) {
            return null;
        }

        // 验证状态
        List<String> validStatuses = Arrays.asList("PENDING", "PAID", "SHIPPED", "COMPLETED", "CANCELLED");
        if (!validStatuses.contains(status)) {
            throw new RuntimeException("无效的订单状态: " + status);
        }

        order.setStatus(status);
        order.setUpdateTime(LocalDateTime.now());
        return order;
    }

    public boolean cancelOrder(Long id) {
        Order order = orders.get(id);
        if (order == null || !"PENDING".equals(order.getStatus())) {
            return false;
        }

        // 恢复库存
        List<OrderItem> items = orderItems.get(id);
        if (items != null) {
            for (OrderItem item : items) {
                Product product = productService.getProductById(item.getProductId());
                if (product != null) {
                    product.setStock(product.getStock() + item.getQuantity());
                }
            }
        }

        order.setStatus("CANCELLED");
        order.setUpdateTime(LocalDateTime.now());
        return true;
    }

    public List<Order> getOrdersByCustomerId(Long customerId) {
        return orders.values().stream()
                .filter(o -> o.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public List<Order> getOrdersByStatus(String status) {
        return orders.values().stream()
                .filter(o -> o.getStatus().equals(status))
                .collect(Collectors.toList());
    }
}
