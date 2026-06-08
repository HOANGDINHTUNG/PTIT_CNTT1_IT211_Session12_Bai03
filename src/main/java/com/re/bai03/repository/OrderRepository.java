package com.re.bai03.repository;

import com.re.bai03.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    private long idCounter = 1;

    public List<Order> findAll() {
        return orders;
    }

    public Optional<Order> findById(Long id) {
        return orders.stream().filter(order -> order.getId().equals(id)).findFirst();
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(idCounter++);
            orders.add(order);
        } else {
            Optional<Order> existingOrder = findById(order.getId());
            if (existingOrder.isPresent()) {
                int index = orders.indexOf(existingOrder.get());
                orders.set(index, order);
            } else {
                orders.add(order);
            }
        }
        return order;
    }

    public boolean deleteById(Long id) {
        return orders.removeIf(order -> order.getId().equals(id));
    }
}
