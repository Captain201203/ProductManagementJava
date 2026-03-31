package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.CartItemEntity;
import com.example.demo.Repository.CartItemRepository;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {
    @Autowired
    private CartItemRepository cartRepository;

    @PostMapping("/add")
    public ResponseEntity<CartItemEntity> addToCart(@RequestBody CartItemEntity item) {
        // Logic check nếu sản phẩm đã có trong giỏ thì cộng dồn quantity
        return ResponseEntity.ok(cartRepository.save(item));
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<List<CartItemEntity>> getCart(@PathVariable String sessionId) {
        return ResponseEntity.ok(cartRepository.findBySessionId(sessionId));
    }
}
