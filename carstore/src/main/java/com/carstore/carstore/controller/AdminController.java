package com.carstore.carstore.controller;

import com.carstore.carstore.entity.Carro;
import com.carstore.carstore.service.CarroService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
  private final CarroService service;

  public AdminController(CarroService service) {
    this.service = service;
  }

  @GetMapping("/carros")
  public String listar(Model model) {
    model.addAttribute("carros", service.listar());
    return "admin-carros";
  }

  @GetMapping("/carros/novo")
  public String novo(Model model) {
    model.addAttribute("carro", new Carro());
    return "admin-carros-form";
  }

  @PostMapping("/carros")
  public String salvar(@Valid @ModelAttribute("carro") Carro carro, BindingResult result) {
    if (result.hasErrors()) {
      return "admin-carros-form";
    }
    service.salvar(carro);
    return "redirect:/admin/carros";
  }

  @GetMapping("/carros/{id}/editar")
  public String editar(@PathVariable Long id, Model model) {
    model.addAttribute("carro", service.buscar(id));
    return "admin-carros-form";
  }

  @PostMapping("/carros/{id}/excluir")
  public String excluir(@PathVariable Long id) {
    service.deletar(id);
    return "redirect:/admin/carros";
  }
}
