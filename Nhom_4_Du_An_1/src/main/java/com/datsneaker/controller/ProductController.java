package com.datsneaker.controller;

import com.datsneaker.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {
    private final ProductService products;
    public ProductController(ProductService products) { this.products = products; }

    @GetMapping("/products")
    public String products(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("products", products.search(keyword));
        model.addAttribute("keyword", keyword);
        return "products";
    }

    @GetMapping("/products/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("product", products.get(id));
        return "product-detail";
    }
}
