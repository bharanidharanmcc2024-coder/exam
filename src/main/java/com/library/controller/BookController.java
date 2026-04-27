package com.library.lib.controller;

import com.library.lib.model.Book;
import com.library.lib.repository.BookRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepo;

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        if (session.getAttribute("user") == null)
            return "redirect:/login";
        model.addAttribute("books", bookRepo.findAll());
        return "home";
    }

    @PostMapping("/add")
    public String addBook(@RequestParam String title,
                          @RequestParam String author) {
        Book b = new Book();
        b.setTitle(title);
        b.setAuthor(author);
        b.setStatus("available");
        bookRepo.save(b);
        return "redirect:/home";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepo.deleteById(id);
        return "redirect:/home";
    }
}