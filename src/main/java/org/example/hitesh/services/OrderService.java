package org.example.hitesh.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.hitesh.dto.OrderItemRequest;
import org.example.hitesh.dto.OrderRequest;
import org.example.hitesh.entities.Order;
import org.example.hitesh.entities.OrderItem;
import org.example.hitesh.entities.Product;
import org.example.hitesh.repositories.OrderRepository;
import org.example.hitesh.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order createOrder(OrderRequest orderRequest){
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;
        Order order = new Order();
        order.setCustomerName(orderRequest.getCustomerName());
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        order.setStatus("CONFIRMED");
        for(OrderItemRequest orderItemRequest : orderRequest.getItems()){
            Product product = productRepository.findById(orderItemRequest.getProductId())
                    .orElseThrow(()->new RuntimeException("Product not found"));
            if(product.getStockQuantity() < orderItemRequest.getQuantity()){
                throw new RuntimeException("Not enough stock");
            }
            BigDecimal priceOfMyItem = product.getPrice().multiply(BigDecimal.valueOf(orderItemRequest.getQuantity()));
            totalPrice = totalPrice.add(priceOfMyItem);
            product.setStockQuantity(product.getStockQuantity() - orderItemRequest.getQuantity());
            productRepository.save(product);
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(orderItemRequest.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();
            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        order.setTotalPrice(totalPrice);
        return orderRepository.save(order);
    }

    public List<Order> getOrders(){
        return orderRepository.findAll();
    }
}
