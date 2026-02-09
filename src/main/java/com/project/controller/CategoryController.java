package com.project.controller;

import com.project.entity.Category;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class CategoryController {

    @GetMapping("/categories")
    public String categories(Model model) {

        List<Category> categories = List.of(
                new Category(1L, "Fiction",
                        "Explore stories, novels and imagination",
                        "fiction.jpeg"),

                new Category(2L, "Science",
                        "Physics, Chemistry, Biology & more",
                        "science.jpeg"),

                new Category(3L, "History",
                        "Dive into world history & civilizations",
                        "history.png"),

                new Category(4L, "Recipe",
                        "Crafted with Passion & Flavor",
                        "re.jpeg"),

                new Category(5L, "Story",
                        "Adventure Is Just A Page Away",
                        "story.jpg")
        );

        model.addAttribute("categories", categories);
        return "categories";
    }
}
