package com.example.paddy.controller;

import com.example.paddy.entity.PaddyDisease;
import com.example.paddy.repository.PaddyDiseaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private PaddyDiseaseRepository repository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("count", repository.count());
        return "index";
    }

    @GetMapping("/add-form")
    public String addForm() {
        return "add-disease";
    }

    @PostMapping("/add")
    public String addDisease(@RequestParam String name, 
                           @RequestParam String symptoms, 
                           @RequestParam String solution) {
        PaddyDisease disease = new PaddyDisease(name, symptoms, solution);
        repository.save(disease);
        return "redirect:/diseases";
    }

    @GetMapping("/diseases")
    public String allDiseases(Model model) {
        model.addAttribute("diseases", repository.findAll());
        return "diseases";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
    @GetMapping("/detect")
public String detectPage() {
    return "detect";
}
}