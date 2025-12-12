package com.YassineKhalifa.gestionEvents.Controller;

import com.YassineKhalifa.gestionEvents.Entity.TypeEvenement;
import com.YassineKhalifa.gestionEvents.Repository.TypeEvenementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class TypeEvenementController {

    private final TypeEvenementRepository typeEvenementRepository;

    @GetMapping("/types")
    public String listTypes(Model model) {
        model.addAttribute("types", typeEvenementRepository.findAll());
        return "types/list";
    }
    @GetMapping("/types/new")
    public String showAddForm(Model model) {
        model.addAttribute("type", new TypeEvenement());
        return "types/form";
    }
    @PostMapping("/types")
    public String createType(@RequestParam String nom) {
        TypeEvenement t = new TypeEvenement();
        t.setNom(nom);
        typeEvenementRepository.save(t);
        return "redirect:/types";
    }
    @PostMapping("/types/delete/{id}")
    public String deleteType(@PathVariable Long id) {
        typeEvenementRepository.deleteById(id);
        return "redirect:/types";
    }
}