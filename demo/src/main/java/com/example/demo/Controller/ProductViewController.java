package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.Service.ProductService;

@Controller
public class ProductViewController {

    @Autowired
    private ProductService productService;

    // Truy cập: http://localhost:8080/shop
    @GetMapping("/shop")
    public String showShop(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products/index"; 
    }
}