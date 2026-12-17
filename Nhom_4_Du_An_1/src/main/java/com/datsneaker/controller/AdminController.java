
package com.datsneaker.controller;

import com.datsneaker.entity.Account;
import com.datsneaker.entity.Product;
import com.datsneaker.entity.CustomerOrder;
import com.datsneaker.repository.OrderItemRepository;
import com.datsneaker.repository.OrderRepository;
import com.datsneaker.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService products;
    private final OrderRepository orders;
    private final OrderItemRepository orderItems;

    public AdminController(
            ProductService products,
            OrderRepository orders,
            OrderItemRepository orderItems) {
        this.products = products;
        this.orders = orders;
        this.orderItems = orderItems;
    }

    // Kiem tra quyen ADMIN
    private boolean isAdmin(HttpSession session) {
        Account account = (Account) session.getAttribute("loggedInUser");
        return account != null && "ADMIN".equals(account.getRole());
    }

    // Trang chu Admin
    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("productCount", products.all().size());
        model.addAttribute("orderCount", orders.count());
        model.addAttribute("orders",
                orders.findAllByOrderByCreatedAtDesc());

        return "admin/dashboard";
    }

    // Danh sach san pham
    @GetMapping("/products")
    public String list(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("products", products.all());
        return "admin/products";
    }

    // Form them san pham
    @GetMapping("/products/new")
    public String createForm(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("product", new Product());
        return "admin/product-form";
    }

    // Form sua san pham
    @GetMapping("/products/edit/{id}")
    public String editForm(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("product", products.get(id));
        return "admin/product-form";
    }

    // Luu san pham
    @PostMapping("/products/save")
    public String save(
            @ModelAttribute Product product,
            HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        products.save(product);
        return "redirect:/admin/products";
    }

    // Xoa san pham
    @PostMapping("/products/delete/{id}")
    public String delete(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        products.delete(id);
        return "redirect:/admin/products";
    }

    // =====================================
    // QUAN LY DON HANG
    // =====================================

    // Danh sach don hang
    @GetMapping("/orders")
    public String orderList(
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) return "redirect:/login";

        model.addAttribute("orders",
                orders.findAllByOrderByCreatedAtDesc());

        return "admin/orders";
    }

    // Chi tiet don hang
    @GetMapping("/orders/{id}")
    public String orderDetail(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) return "redirect:/login";

        CustomerOrder order = orders.findById(id).orElse(null);

        if (order == null) {
            return "redirect:/admin/orders";
        }

        model.addAttribute("order", order);
        model.addAttribute("items", orderItems.findByOrderId(id));

        return "admin/order-detail";
    }

    // Cap nhat trang thai don hang
    @PostMapping("/orders/update-status/{id}")
    public String updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status,
            HttpSession session) {

        if (!isAdmin(session)) return "redirect:/login";

        CustomerOrder order = orders.findById(id).orElse(null);

        if (order == null) {
            return "redirect:/admin/orders";
        }

        if (!status.equals("Đang xử lý")
                && !status.equals("Đã xác nhận")
                && !status.equals("Đang giao")
                && !status.equals("Hoàn thành")
                && !status.equals("Đã hủy")) {
            return "redirect:/admin/orders/" + id;
        }

        order.setStatus(status);
        orders.save(order);

        return "redirect:/admin/orders/" + id;
    }
}
