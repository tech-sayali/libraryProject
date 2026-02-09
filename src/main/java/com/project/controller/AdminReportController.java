package com.project.controller;

import com.project.entity.Feedback;
import com.project.entity.User;
import com.project.model.Book;
import com.project.repository.FeedbackRepository;
import com.project.repository.PurchaseRepository;
import com.project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin/reports")
public class AdminReportController {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    // ✅ Reports Dashboard
    @GetMapping
    public String reportsDashboard(Model model) {

        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalFeedback", feedbackRepository.count()); // already handled earlier

        // 🔥 FIX FOR BOOK COUNT (MANUAL BOOKS)
        model.addAttribute("totalBooks", AdminBookStore.books.size());

        model.addAttribute("purchases", purchaseRepository.findAll());


        // 🔥 PURCHASE COUNT
        model.addAttribute("totalPurchases",
                purchaseRepository.count());


        return "admin-reports";
    }


    // ✅ Users Report
    @GetMapping("/users")
    public String reportUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "report-users";
    }

    // ✅ Feedback Report
    @GetMapping("/feedback")
    public String reportFeedback(Model model) {
        model.addAttribute("feedbackList", feedbackRepository.findAll());
        return "report-feedback";
    }

    // ✅ Books Report
    @GetMapping("/books")
    public String reportBooks(Model model) {
        model.addAttribute("books", AdminBookStore.books);
        return "report-books"; // MUST match html file name
    }

    @GetMapping("/issue-return")
    public String issueReturnReport(Model model) {

        List<Book> books = AdminBookStore.books;

        long total = books.size();
        long available = books.stream()
                .filter(b -> "AVAILABLE".equalsIgnoreCase(b.getStatus()))
                .count();

        long issued = books.stream()
                .filter(b -> "ISSUED".equalsIgnoreCase(b.getStatus()))
                .count();

        model.addAttribute("books", books);
        model.addAttribute("total", total);
        model.addAttribute("available", available);
        model.addAttribute("issued", issued);

        return "report-issue-return";
    }

    // ✅ PURCHASE REPORT PAGE
    @GetMapping("/purchases")
    public String purchaseReport(Model model) {
        model.addAttribute("purchases", purchaseRepository.findAll());
        return "report-purchases";
    }


}
