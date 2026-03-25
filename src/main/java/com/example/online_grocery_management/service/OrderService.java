package com.example.online_grocery_management.service;

import com.example.online_grocery_management.entity.Customer;
import com.example.online_grocery_management.entity.GroceryItem;
import com.example.online_grocery_management.entity.Order;
import com.example.online_grocery_management.exception.ResourceNotFoundException;
import com.example.online_grocery_management.repository.CustomerRepository;
import com.example.online_grocery_management.repository.GroceryItemRepository;
import com.example.online_grocery_management.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final GroceryItemRepository itemRepo;

    public Order create(Long customerId, List<Long> itemIds) {

        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<GroceryItem> items = itemRepo.findAllById(itemIds);

        double total = items.stream()
                .mapToDouble(GroceryItem::getPrice)
                .sum();

        Order order = new Order();
        order.setCustomer(customer);
        order.setItems(items);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(total);

        return orderRepo.save(order);
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public Order getById(Long id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public void delete(Long id) {
        orderRepo.deleteById(id);
    }
}

