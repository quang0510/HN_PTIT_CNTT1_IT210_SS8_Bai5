package org.example.ss8_bai5.bai5.controller;


import jakarta.validation.Valid;
import org.example.ss8_bai5.bai5.model.TourDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class TourController {

    @GetMapping("/create-tour")
    public String showForm(Model model) {
        model.addAttribute("tourDto", new TourDto());
        return "create-tour";
    }

    @PostMapping("/create-tour")
    public String submitForm(@Valid @ModelAttribute("tourDto") TourDto tourDto,
                             BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "create-tour";
        }
        return "redirect:/tours";
    }
}