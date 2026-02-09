package com.project.controller;

import com.project.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/login")
    public String adminLogin() {
        return "admin-login";
    }

    @PostMapping("/login")
    public String adminLoginProcess(@RequestParam String username,
                                    @RequestParam String password,
                                    Model model) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", true);
        return "admin-login";
    }

    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }

    // ✅ VIEW BOOKS
    @GetMapping("/view-books")
    public String viewBooks(Model model) {
        model.addAttribute("books", AdminBookStore.books);
        return "admin-books";
    }

    // ✅ ISSUE / RETURN PAGE
    @GetMapping("/issue-return")
    public String issueReturn(Model model) {
        model.addAttribute("books", AdminBookStore.books);
        return "issue-return";
    }

    // ✅ UPDATE STATUS
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam("bookId") Long bookId,
                               @RequestParam("status") String status) {
        Book book = AdminBookStore.getBookById(bookId);
        if (book != null) {
            book.setStatus(status);
        }
        return "redirect:/admin/dashboard";
    }
}
