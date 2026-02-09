package com.project.controller;

import com.project.model.Book;
import com.project.entity.Purchase;
import com.project.repository.PurchaseRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class PaymentController {

    @Autowired
    private PurchaseRepository purchaseRepository;


    // 🔹 PAYMENT PAGE
    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable Long id, Model model) {

        Book book = getTempBookById(id);
        model.addAttribute("book", book);

        return "payment";
    }

    @PostMapping("/payment/success")
    public String paymentSuccess(@RequestParam Long bookId,
                                 HttpSession session) {

        // 1️⃣ get logged-in user email
        String userEmail = (String) session.getAttribute("loggedInUser");

        if (userEmail == null) {
            return "redirect:/login";
        }

        // 2️⃣ get book details
        Book book = getTempBookById(bookId);

        // 3️⃣ create Purchase entity
        Purchase purchase = new Purchase();
        purchase.setUserEmail(userEmail);
        purchase.setBookId(book.getId());
        purchase.setBookTitle(book.getTitle());
        purchase.setPrice(book.getPrice());
        purchase.setStatus("PAID");

        // 4️⃣ SAVE TO DATABASE 🔥🔥🔥
        purchaseRepository.save(purchase);

        return "payment-success";
    }




    // 🔹 TEMP BOOK DATA (manual books – no DB)
    private Book getTempBookById(Long id) {
        return List.of(
                        new Book(1L, "Fulpakharu", 399, "fulpakharu.jpeg"),
                        new Book(2L, "History of India", 999, "history.jpeg"),
                        new Book(3L, "Ice-Cream Recipe Book", 599, "icecream.jpeg"),
                        new Book(4L, "History Of Rajasthan", 499, "history of rajasthan.jpeg"),
                        new Book(5L, "Programming With JAVA", 690, "java programing.jpg"),
                        new Book(6L, "Pari Katha", 550, "pari katha.jpeg"),
                        new Book(7L, "Programming In Python", 360, "programing in python.jpeg"),
                        new Book(8L, "Ran Fule", 630, "ran phule.jpeg"),
                        new Book(9L, "Madhura's Recipe", 459, "recepie2.jpeg"),
                        new Book(10L, "SHIVAJI- The Grand Rebel", 499, "shivaji the grand rebel.jpg"),
                        new Book(11L, "Suruchi", 499, "suruchi.jpeg"),
                        new Book(12L, "The Magic", 499, "the magic.jpg")
                ).stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElseThrow();
    }
}
