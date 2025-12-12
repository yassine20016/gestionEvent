package com.YassineKhalifa.gestionEvents.Controller;

import com.YassineKhalifa.gestionEvents.Entity.Organisateur;
import com.YassineKhalifa.gestionEvents.Repository.OrganisateurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@AllArgsConstructor
@RequestMapping("/api/organisateurs")
public class OrganisateurRestController {

    private final OrganisateurRepository organisateurRepository;

    @GetMapping
    public List<Organisateur> getAll() {
        return organisateurRepository.findAll();
    }

    @PostMapping
    public Organisateur add(@RequestBody Organisateur o) {
        return organisateurRepository.save(o);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        organisateurRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Organisateur update(@PathVariable Long id, @RequestBody Organisateur modifie) {
        if (!organisateurRepository.existsById(id)) {
            throw new RuntimeException("Organisateur non trouvé");
        }
        modifie.setId(id);
        return organisateurRepository.save(modifie);
    }
}