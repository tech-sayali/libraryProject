package com.project.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class BuyController {

    @GetMapping("/buy/{id}")
    public String buyBook(@PathVariable Long id, HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            session.setAttribute("pendingBookId", id);
            return "redirect:/login";
        }

        return "redirect:/payment/" + id;
    }
}
