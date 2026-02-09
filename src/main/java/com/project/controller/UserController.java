package com.project.controller;

import com.project.entity.User;
import com.project.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Registration Page
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Save Registration
    @PostMapping("/register")
    public String registerUser(User user, Model model) {
        if (userService.findByEmail(user.getEmail()) != null) {
            model.addAttribute("error", "Email already registered");
            return "register";
        }
        userService.saveUser(user);
        return "redirect:/login";
    }

    // Login Page
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Handle Login
    @PostMapping("/login")
    public String loginUser(String email, String password,
                            HttpSession session, Model model) {

        if (userService.authenticate(email, password)) {

            session.setAttribute("loggedInUser", email);

            // 🔥 NEW LOGIC (does NOT affect existing flow)
            Long pendingBookId = (Long) session.getAttribute("pendingBookId");
            if (pendingBookId != null) {
                session.removeAttribute("pendingBookId");
                return "redirect:/payment/" + pendingBookId;
            }

            // default behaviour (unchanged)
            return "redirect:/dashboard";

        } else {
            model.addAttribute("error", "Invalid email or password");
            return "login";
        }
    }

}
