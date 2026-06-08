package com.re.bai03.service;

import com.re.bai03.exception.ResourceNotFoundException;
import com.re.bai03.model.Order;
import com.re.bai03.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order existingOrder = getOrderById(id);
        existingOrder.setCustomerName(orderDetails.getCustomerName());
        existingOrder.setProduct(orderDetails.getProduct());
        existingOrder.setQuantity(orderDetails.getQuantity());
        existingOrder.setTotalAmount(orderDetails.getTotalAmount());
        return orderRepository.save(existingOrder);
    }

    public void deleteOrder(Long id) {
        Order existingOrder = getOrderById(id);
        orderRepository.deleteById(id);
    }
}
