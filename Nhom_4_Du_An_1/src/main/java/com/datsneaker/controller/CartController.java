package com.datsneaker.controller;

import com.datsneaker.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@Controller
public class CartController {
    private final ProductService products;
    public CartController(ProductService products) { this.products = products; }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> cart(HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        if (cart == null) { cart = new LinkedHashMap<>(); session.setAttribute("cart", cart); }
        return cart;
    }

    @PostMapping("/cart/add")
    public String add(@RequestParam Long productId, @RequestParam(defaultValue = "1") int quantity,
                      @RequestParam(defaultValue = "40") int size, HttpSession session) {
        if (quantity < 1) quantity = 1;
        cart(session).merge(productId, quantity, Integer::sum);
        @SuppressWarnings("unchecked")
        Map<Long, Integer> sizes = (Map<Long, Integer>) session.getAttribute("cartSizes");
        if (sizes == null) sizes = new HashMap<>();
        sizes.put(productId, size);
        session.setAttribute("cartSizes", sizes);
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String view(HttpSession session, Model model) {
        Map<Long, Integer> cart = cart(session);
        List<Map<String, Object>> lines = new ArrayList<>();
        double total = 0;
        for (var entry : cart.entrySet()) {
            var product = products.get(entry.getKey());
            double lineTotal = product.getPrice().doubleValue() * entry.getValue();
            total += lineTotal;
            Map<String, Object> line = new HashMap<>();
            line.put("product", product);
            line.put("quantity", entry.getValue());
            line.put("lineTotal", lineTotal);
            lines.add(line);
        }
        model.addAttribute("lines", lines);
        model.addAttribute("total", total);
        return "cart";
    }

    @PostMapping("/cart/update")
    public String update(@RequestParam Long productId, @RequestParam int quantity, HttpSession session) {
        Map<Long, Integer> cart = cart(session);
        if (quantity <= 0) cart.remove(productId); else cart.put(productId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String remove(@RequestParam Long productId, HttpSession session) {
        cart(session).remove(productId);
        return "redirect:/cart";
    }
}
