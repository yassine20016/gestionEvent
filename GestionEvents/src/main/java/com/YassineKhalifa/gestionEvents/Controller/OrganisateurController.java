package com.YassineKhalifa.gestionEvents.Controller;

import com.YassineKhalifa.gestionEvents.Entity.Organisateur;
import com.YassineKhalifa.gestionEvents.Repository.OrganisateurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@AllArgsConstructor
public class OrganisateurController {

    private final OrganisateurRepository organisateurRepository;
    @GetMapping("/organisateurs")
    public String listOrganisateurs(Model model) {
        model.addAttribute("organisateurs", organisateurRepository.findAll());
        return "organisateurs/list";
    }
    @GetMapping("/organisateurs/new")
    public String showAddForm(Model model) {
        model.addAttribute("organisateur", new Organisateur());
        return "organisateurs/form";
    }
    @PostMapping("/organisateurs")
    public String createOrganisateur(
            @RequestParam String nomComplet,
            @RequestParam String email) {

        Organisateur o = new Organisateur();
        o.setNomComplet(nomComplet);
        o.setEmail(email);

        organisateurRepository.save(o);
        return "redirect:/organisateurs";
    }
    @PostMapping("/organisateurs/delete/{id}")
    public String deleteOrganisateur(@PathVariable Long id) {
        organisateurRepository.deleteById(id);
        return "redirect:/organisateurs";
    }
}