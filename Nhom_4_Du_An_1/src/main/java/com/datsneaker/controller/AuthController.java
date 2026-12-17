package com.datsneaker.controller;

import com.datsneaker.entity.Account;
import com.datsneaker.repository.AccountRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final AccountRepository accounts;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(AccountRepository accounts) { this.accounts = accounts; }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String fullName, @RequestParam String username,
                           @RequestParam String email, @RequestParam String password, Model model) {
        if (password.length() < 6) {
            model.addAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự.");
            return "register";
        }
        if (accounts.existsByUsername(username) || accounts.existsByEmail(email)) {
            model.addAttribute("error", "Tên đăng nhập hoặc email đã tồn tại.");
            return "register";
        }
        Account account = new Account();
        account.setFullName(fullName);
        account.setUsername(username);
        account.setEmail(email);
        account.setPassword(encoder.encode(password));
        account.setRole("USER");
        accounts.save(account);
        return "redirect:/login?registered";
    }

    @GetMapping("/login")
    public String loginForm() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password,
                        HttpSession session, Model model) {
        Account account = accounts.findByUsername(username).orElse(null);
        if (account == null || !encoder.matches(password, account.getPassword())) {
            model.addAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng.");
            return "login";
        }
        session.setAttribute("loggedInUser", account);
        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
