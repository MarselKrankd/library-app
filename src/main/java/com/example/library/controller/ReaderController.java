package com.example.library.controller;

import com.example.library.entity.Reader;
import com.example.library.service.ReaderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/readers")
@RequiredArgsConstructor
public class ReaderController {

    private final ReaderService readerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("readers", readerService.findAll());
        return "readers/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("reader", new Reader());
        return "readers/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("reader") Reader reader,
                       BindingResult binding) {
        if (binding.hasErrors()) {
            return "readers/form";
        }
        readerService.save(reader);
        return "redirect:/readers";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("reader", readerService.findById(id));
        return "readers/form";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            readerService.deleteById(id);
        } catch (IllegalStateException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/readers";
    }
}
