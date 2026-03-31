package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entity.OrderEntity;
import com.example.demo.Service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private OrderService orderService;

    // 1. Hiển thị trang nhập thông tin (Tên, Địa chỉ...)
    @GetMapping
    public String showCheckoutPage(Model model) {
        model.addAttribute("order", new OrderEntity());
        return "cart/checkout"; // Trỏ đến templates/cart/checkout.html
    }

    // 2. Xử lý nút "Xác nhận đặt hàng" từ Form
    @PostMapping("/place")
    public String placeOrder(@ModelAttribute("order") OrderEntity order, HttpSession session) {
        String sessionId = session.getId();
        
        // Gọi Service xử lý logic: Tính tổng tiền, trừ kho, lưu đơn, xóa giỏ
        orderService.placeOrder(order, sessionId);
        
        return "redirect:/checkout/success";
    }

    // 3. Trang thông báo thành công
    @GetMapping("/success")
    public String showSuccess() {
        return "cart/success"; // Bạn cần tạo thêm file success.html
    }
}