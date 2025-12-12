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

@RestController
@CrossOrigin("*")
@AllArgsConstructor
@RequestMapping("/api/evenements")
public class EvenementRestController {

    private final EvenementRepository evenementRepository;

    @GetMapping("/")
    public String home() {
        return "index";
    }
    @GetMapping
    public List<Evenement> getAllEvenements() {
        return evenementRepository.findAll();
    }

    @PostMapping
    public Evenement addEvenement(@RequestBody Evenement evenement) {
        return evenementRepository.save(evenement);
    }

    @DeleteMapping("/{id}")
    public void deleteEvenement(@PathVariable Long id) {
        evenementRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Evenement updateEvenement(@PathVariable Long id, @RequestBody Evenement evenementModifie) {
        if (!evenementRepository.existsById(id)) {
            throw new RuntimeException("Événement non trouvé avec l'ID : " + id);
        }
        evenementModifie.setId(id);
        return evenementRepository.save(evenementModifie);
    }
}