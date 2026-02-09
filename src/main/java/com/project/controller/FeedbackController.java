package com.project.controller;

import com.project.entity.Feedback;
import com.project.repository.FeedbackRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class FeedbackController {

    private final FeedbackRepository feedbackRepository;

    public FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Show feedback page
    @GetMapping("/feedback")
    public String feedbackPage(HttpSession session, Model model) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        model.addAttribute("feedback", new Feedback());
        return "feedback";
    }

    // Handle feedback submit
    @PostMapping("/feedback")
    public String submitFeedback(Feedback feedback) {
        feedbackRepository.save(feedback);
        return "redirect:/feedback/success";
    }

    // Success page
    @GetMapping("/feedback/success")
    public String feedbackSuccess() {
        return "feedback-success";
    }
}
