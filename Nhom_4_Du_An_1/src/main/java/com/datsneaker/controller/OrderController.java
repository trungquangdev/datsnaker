package com.datsneaker.controller;

import com.datsneaker.entity.Account;
import com.datsneaker.entity.CustomerOrder;
import com.datsneaker.repository.OrderRepository;
import com.datsneaker.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
public class OrderController {
    private final OrderService orderService;
    private final OrderRepository orders;

    public OrderController(OrderService orderService, OrderRepository orders) {
        this.orderService = orderService;
        this.orders = orders;
    }

    @GetMapping("/checkout")
    public String checkout(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "checkout";
    }

    @SuppressWarnings("unchecked")
    @PostMapping("/checkout")
    public String placeOrder(@RequestParam String receiverName, @RequestParam String phone,
                             @RequestParam String address, @RequestParam(required = false) String note,
                             HttpSession session, Model model) {
        Account account = (Account) session.getAttribute("loggedInUser");
        if (account == null) return "redirect:/login";
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        Map<Long, Integer> sizes = (Map<Long, Integer>) session.getAttribute("cartSizes");
        try {
            var order = orderService.create(account, receiverName, phone, address, note, cart, sizes == null ? Map.of() : sizes);
            session.removeAttribute("cart");
            session.removeAttribute("cartSizes");
            model.addAttribute("order", order);
            return "order-success";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "checkout";
        }
    }


    @GetMapping("/orders")
    public String myOrders(HttpSession session, Model model) {

        // Lay tai khoan dang dang nhap
        Account account = (Account) session.getAttribute("loggedInUser");

        // Neu chua dang nhap thi chuyen den trang login
        if (account == null) {
            return "redirect:/login";
        }

        // Lay danh sach don hang cua tai khoan hien tai
        model.addAttribute(
                "orders",
                orders.findByAccountIdOrderByCreatedAtDesc(account.getId())
        );

        return "orders";
    }

}
