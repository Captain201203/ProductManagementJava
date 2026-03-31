package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.CartItemEntity;
import com.example.demo.Repository.CartItemRepository;
import com.example.demo.Repository.ProductRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/cart")
public class CartViewController {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    // 1. Thêm sản phẩm vào giỏ
    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId, 
                           @RequestParam Integer quantity, 
                           HttpSession session) {
        String sessionId = session.getId();
        
        // Kiểm tra xem sản phẩm này đã có trong giỏ của session này chưa
        List<CartItemEntity> currentCart = cartItemRepository.findBySessionId(sessionId);
        CartItemEntity existingItem = currentCart.stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst().orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            cartItemRepository.save(existingItem);
        } else {
            CartItemEntity newItem = new CartItemEntity();
            newItem.setProduct(productRepository.findById(productId).get());
            newItem.setQuantity(quantity);
            newItem.setSessionId(sessionId);
            cartItemRepository.save(newItem);
        }

        return "redirect:/cart"; // Sau khi thêm thì chuyển đến trang xem giỏ hàng
    }

    // 2. Xem giỏ hàng
    @GetMapping
    public String viewCart(Model model, HttpSession session) {
        String sessionId = session.getId();
        List<CartItemEntity> items = cartItemRepository.findBySessionId(sessionId);
        
        double total = items.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cartItems", items);
        model.addAttribute("total", total);
        return "cart/index"; // Trỏ đến templates/cart/index.html
    }
}