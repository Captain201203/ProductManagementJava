package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.CartItemEntity;
import com.example.demo.Entity.OrderEntity;
import com.example.demo.Entity.OrderItemEntity;
import com.example.demo.Entity.ProductEntity;
import com.example.demo.Repository.CartItemRepository;
import com.example.demo.Repository.OrderRepository;
import com.example.demo.Repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {
    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository; // Cần thêm repo này

    @Transactional
    public OrderEntity placeOrder(OrderEntity orderRequest, String sessionId) {
        List<CartItemEntity> cartItems = cartItemRepository.findBySessionId(sessionId);
        if (cartItems == null || cartItems.isEmpty()) throw new RuntimeException("Giỏ hàng trống!");

        double total = 0;
        List<OrderItemEntity> orderItems = new ArrayList<>();

        for (CartItemEntity cart : cartItems) {
            ProductEntity p = cart.getProduct();
            if (p == null) throw new RuntimeException("Sản phẩm không tồn tại");
            
            if (p.getStock() == null) p.setStock(0);
            if (p.getStock() < cart.getQuantity()) {
                throw new RuntimeException("Sản phẩm " + p.getName() + " không đủ hàng!");
            }

            
            OrderItemEntity oi = new OrderItemEntity();
            oi.setProduct(p);
            oi.setQuantity(cart.getQuantity());
            oi.setPriceAtPurchase(p.getPrice());
            oi.setOrder(orderRequest); // Gán item này vào đơn hàng hiện tại
            orderItems.add(oi);

            total += (p.getPrice() == null ? 0 : p.getPrice()) * cart.getQuantity();

            
            p.setStock(p.getStock() - cart.getQuantity());
            productRepository.save(p);
        }

        orderRequest.setOrderItems(orderItems);
        orderRequest.setTotalAmount(total);

       
        OrderEntity savedOrder = orderRepository.save(orderRequest);

       
        cartItemRepository.deleteBySessionId(sessionId);

        return savedOrder;
    }
}
