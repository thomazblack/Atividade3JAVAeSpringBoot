package com.carstore.carstore.controller;

import com.carstore.carstore.service.CarroService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PublicController {
    private final CarroService service;

    public PublicController(CarroService service) { this.service = service; }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("carros", service.listar());
        return "index";
    }

    @GetMapping("/carros/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        model.addAttribute("carro", service.buscar(id));
        return "carros-view";
    }

    @GetMapping("/login")
    public String login() {
        return "admin-login";
    }
}

