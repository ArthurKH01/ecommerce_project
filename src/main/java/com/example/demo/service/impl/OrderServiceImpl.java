package com.example.demo.service.impl;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.event.EmailEvent;
import com.example.demo.dto.event.OrderEvent;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mappers.OrderMapper;
import com.example.demo.model.Order;
import com.example.demo.model.Price;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.model.enums.EmailType;
import com.example.demo.model.enums.OrderStatus;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.RabbitMQProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl {
    final UserRepository userRepository;
    final ProductRepository productRepository;
    final OrderRepository orderRepository;
    final OrderMapper orderMapper;
    final RabbitMQProducer rabbitMQProducer;


    @Transactional
    public OrderDto createOrder(String email, OrderDto orderDto) {
        User user = getUserByEmail(email);
        Product product = getProductById(orderDto);
        Order order = orderMapper.toEntity(orderDto);
        order.setUser(user);
        order.setProduct(product);
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus(OrderStatus.PENDING);

        calculateTotalPrice(order, product, orderDto.quantity());

        Order savedOrder = orderRepository.save(order);

        OrderEvent orderEvent = OrderEvent.builder()
                .orderId(savedOrder.getId())
                .userEmail(email)
                .orderStatus(savedOrder.getOrderStatus())
                .totalAmount(savedOrder.getTotalPrice())
                .eventTime(LocalDateTime.now())
                .build();

        rabbitMQProducer.sendOrderEvent(orderEvent);

        return orderMapper.toDto(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getUserOrders(String email) {
        User user = getUserByEmail(email);
        List<Order> orders = orderRepository.findByUserId(user.getId());
        return orderMapper.toDtoList(orders);
    }

    @Transactional(readOnly = true)
    public OrderDto getUserOrderById(String email, Long id) {
        User user = getUserByEmail(email);
        Order order = getOrderEntityById(id);
        return orderMapper.toDto(order);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getUserOrdersByStatus(String email, OrderStatus orderStatus) {
        User user = getUserByEmail(email);
        List<Order> order = orderRepository.findByUserIdAndOrderStatus(user.getId(), orderStatus);
        return orderMapper.toDtoList(order);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getOrdersByStatus(OrderStatus status) {
        List<Order> orders = orderRepository.findByOrderStatus(status);
        return orderMapper.toDtoList(orders);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> getAllOrders() {
        return orderMapper.toDtoList(orderRepository.findAll());
    }

    @Transactional
    public OrderDto updateOrderStatus(String email, Long id, OrderStatus orderStatus) {
        User user = getUserByEmail(email);
        Order order = getOrderEntityById(id);

        order.setOrderStatus(orderStatus);
        Order updatedOrder = orderRepository.save(order);

        OrderEvent orderEvent = OrderEvent.builder()
                .orderId(id)
                .userEmail(email)
                .orderStatus(orderStatus)
                .totalAmount(updatedOrder.getTotalPrice())
                .eventTime(LocalDateTime.now())
                .build();

        rabbitMQProducer.sendOrderEvent(orderEvent);

        EmailEvent emailEvent = EmailEvent.builder()
                .to(email)
                .subject("Order Status Updated")
                .content("Your order #" + id + " status has been updated to: " + orderStatus)
                .emailType(EmailType.ORDER_UPDATE)
                .build();

        rabbitMQProducer.sendEmailEvent(emailEvent);

        return orderMapper.toDto(updatedOrder);
    }

    @Transactional
    public void cancelOrder(String email, Long id) {
        User user = getUserByEmail(email);
        Order order = getOrderEntityById(id);

        order.setOrderStatus(OrderStatus.CANCELED);
        orderRepository.save(order);
    }

    private Order getOrderEntityById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }

    private Product getProductById(OrderDto orderDto) {
        return productRepository.findById(orderDto.productId())
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", orderDto.productId()));
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email",  email));
    }

    private void calculateTotalPrice(Order order, Product product, Integer quantity) {
        double price = product.getPrices().stream()
                .mapToDouble(Price::getAmount)
                .findFirst()
                .orElse(0.0);
        double total = price * quantity;
        order.setTotalPrice(total);
    }
}
