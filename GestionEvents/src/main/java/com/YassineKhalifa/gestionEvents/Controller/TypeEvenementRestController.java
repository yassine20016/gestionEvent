package com.YassineKhalifa.gestionEvents.Controller;

import com.YassineKhalifa.gestionEvents.Entity.TypeEvenement;
import com.YassineKhalifa.gestionEvents.Repository.TypeEvenementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@CrossOrigin("*")
@AllArgsConstructor
@RequestMapping("/api/types")
public class TypeEvenementRestController {

    private final TypeEvenementRepository typeEvenementRepository;

    @GetMapping
    public List<TypeEvenement> getAll() {
        return typeEvenementRepository.findAll();
    }

    @PostMapping
    public TypeEvenement add(@RequestBody TypeEvenement t) {
        return typeEvenementRepository.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        typeEvenementRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public TypeEvenement update(@PathVariable Long id, @RequestBody TypeEvenement modifie) {
        if (!typeEvenementRepository.existsById(id)) {
            throw new RuntimeException("Type non trouvé");
        }
        modifie.setId(id);
        return typeEvenementRepository.save(modifie);
    }
}