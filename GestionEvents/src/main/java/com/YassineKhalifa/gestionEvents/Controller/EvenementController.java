package com.YassineKhalifa.gestionEvents.Controller;

import com.YassineKhalifa.gestionEvents.Entity.Evenement;
import com.YassineKhalifa.gestionEvents.Entity.Organisateur;
import com.YassineKhalifa.gestionEvents.Entity.TypeEvenement;
import com.YassineKhalifa.gestionEvents.Repository.EvenementRepository;
import com.YassineKhalifa.gestionEvents.Repository.OrganisateurRepository;
import com.YassineKhalifa.gestionEvents.Repository.TypeEvenementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@AllArgsConstructor
public class EvenementController {

    private final EvenementRepository evenementRepository;
    private final OrganisateurRepository organisateurRepository;
    private final TypeEvenementRepository typeEvenementRepository;
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("organisateurs", organisateurRepository.findAll());
        return "index";
    }
    @GetMapping("/evenements")
    public String listEvenements(Model model) {
        model.addAttribute("evenements", evenementRepository.findAll());
        return "evenements/list";
    }

    @GetMapping("/evenements/new")
    public String showAddForm(Model model) {
        model.addAttribute("evenement", new Evenement());
        model.addAttribute("organisateurs", organisateurRepository.findAll());
        model.addAttribute("types", typeEvenementRepository.findAll());
        return "evenements/form";
    }
    @PostMapping("/evenements")
    public String createEvenement(
            @RequestParam String titre,
            @RequestParam(required = false) String description,
            @RequestParam LocalDate date,
            @RequestParam String lieu,
            @RequestParam Long organisateurId,
            @RequestParam(required = false) Long[] typeIds) {

        Evenement evenement = new Evenement();
        evenement.setTitre(titre);
        evenement.setDescription(description);
        evenement.setDate(date);
        evenement.setLieu(lieu);

        Organisateur organisateur = organisateurRepository.findById(organisateurId)
                .orElseThrow(() -> new RuntimeException("Organisateur introuvable"));
        evenement.setOrganisateur(organisateur);

        if (typeIds != null) {
            Set<TypeEvenement> types = new HashSet<>();
            for (Long id : typeIds) {
                TypeEvenement type = typeEvenementRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Type invalide"));
                types.add(type);
            }
            evenement.setTypes(types);
        }
        evenementRepository.save(evenement);
        return "redirect:/evenements";
    }
}