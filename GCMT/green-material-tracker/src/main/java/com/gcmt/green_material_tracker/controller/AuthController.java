package com.gcmt.green_material_tracker.controller;

import com.gcmt.green_material_tracker.model.User;
import com.gcmt.green_material_tracker.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping({"/", "/home"})
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User u = userService.login(email, password);
        if (u == null) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
        session.setAttribute("user", u);
        if ("ADMIN".equals(u.getRole())) return "redirect:/admin";
        return "redirect:/materials";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(User user, Model model) {
        user.setRole("USER");
        boolean ok = userService.register(user);
        if (!ok) {
            model.addAttribute("error", "Registration failed (email exists)");
            return "register";
        }
        model.addAttribute("msg", "Registered — login now.");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
