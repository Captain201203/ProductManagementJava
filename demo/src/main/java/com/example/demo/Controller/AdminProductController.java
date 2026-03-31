package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.Entity.ProductEntity;
import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Service.ProductService;

@Controller
@RequestMapping("/admin/products")
public class AdminProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryRepository categoryRepository;

    // Hiển thị danh sách sản phẩm trên trang HTML
    @GetMapping({"", "/"})
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin/product-list";
    }

    // Mở form thêm sản phẩm
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new ProductEntity());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/product-form";
    }

    // Xử lý lưu sản phẩm từ Form
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") ProductEntity product) {
        productService.saveProduct(product);
        return "redirect:/admin/products"; // Sau khi lưu xong thì quay về trang danh sách
    }

    // Xóa sản phẩm qua link
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }
}