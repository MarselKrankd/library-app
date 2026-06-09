package com.example.library.controller;

import com.example.library.entity.Delivery;
import com.example.library.service.BookService;
import com.example.library.service.DeliveryService;
import com.example.library.service.ReaderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;
    private final BookService bookService;
    private final ReaderService readerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("deliveries", deliveryService.findAll());
        return "deliveries/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        Delivery delivery = new Delivery();
        delivery.setDateInput(LocalDate.now());
        model.addAttribute("delivery", delivery);
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("readers", readerService.findAll());
        return "deliveries/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("delivery") Delivery delivery,
                       BindingResult binding,
                       Model model,
                       RedirectAttributes ra) {
        if (binding.hasErrors()) {
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("readers", readerService.findAll());
            return "deliveries/form";
        }
        try {
            deliveryService.save(delivery);
        } catch (IllegalArgumentException ex) {
            binding.reject("dateOutput", ex.getMessage());
            model.addAttribute("books", bookService.findAll());
            model.addAttribute("readers", readerService.findAll());
            return "deliveries/form";
        }
        return "redirect:/deliveries";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("delivery", deliveryService.findById(id));
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("readers", readerService.findAll());
        return "deliveries/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        deliveryService.deleteById(id);
        return "redirect:/deliveries";
    }
}
