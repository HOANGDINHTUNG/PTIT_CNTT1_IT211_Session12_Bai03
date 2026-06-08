package com.re.bai03.service;

import com.re.bai03.model.Order;
import com.re.bai03.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        // Arrange
        Order order1 = new Order(1L, "Nguyen Van A", "Laptop", 1, 1500.0);
        Order order2 = new Order(2L, "Tran Thi B", "Mouse", 2, 50.0);
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order1, order2));

        // Act
        List<Order> result = orderService.getAllOrders();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void getOrderById_Found() {
        // Arrange
        Order order = new Order(1L, "Nguyen Van A", "Laptop", 1, 1500.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        Order result = orderService.getOrderById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getProduct());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        // Arrange
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(99L);
        });
        
        assertEquals("Order not found with id: 99", exception.getMessage());
        verify(orderRepository, times(1)).findById(99L);
    }

    @Test
    void addOrder_Success() {
        // Arrange
        Order inputOrder = new Order(null, "Nguyen Van C", "Keyboard", 3, 150.0);
        Order savedOrder = new Order(1L, "Nguyen Van C", "Keyboard", 3, 150.0);
        
        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        // Act
        Order result = orderService.addOrder(inputOrder);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van C", result.getCustomerName());
        verify(orderRepository, times(1)).save(inputOrder);
    }

    @Test
    void updateOrder_Success() {
        // Arrange
        Order existingOrder = new Order(1L, "Nguyen Van A", "Laptop", 1, 1500.0);
        Order updateDetails = new Order(null, "Nguyen Van A Updated", "Laptop Pro", 2, 3000.0);
        
        when(orderRepository.findById(1L)).thenReturn(Optional.of(existingOrder));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Order result = orderService.updateOrder(1L, updateDetails);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Nguyen Van A Updated", result.getCustomerName());
        assertEquals("Laptop Pro", result.getProduct());
        assertEquals(2, result.getQuantity());
        assertEquals(3000.0, result.getTotalAmount());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).save(existingOrder);
    }

    @Test
    void deleteOrder_RemovesElement() {
        // Arrange
        Order existingOrder = new Order(1L, "Nguyen Van A", "Laptop", 1, 1500.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(existingOrder));
        when(orderRepository.deleteById(1L)).thenReturn(true);

        // Act
        orderService.deleteOrder(1L);

        // Assert
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).deleteById(1L);
    }
}
