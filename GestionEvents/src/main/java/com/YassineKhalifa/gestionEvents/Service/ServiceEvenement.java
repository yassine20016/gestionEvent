package com.YassineKhalifa.gestionEvents.Service;

import com.YassineKhalifa.gestionEvents.Entity.Evenement;
import com.YassineKhalifa.gestionEvents.Repository.EvenementRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceEvenement implements IServiceEvenement {

    private final EvenementRepository evenementRepository;

    @Override
    public Evenement createEvenement(Evenement e) {
        return evenementRepository.save(e);
    }

    @Override
    public Evenement findEvenementById(Long id) {
        return evenementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Événement non trouvé"));
    }

    @Override
    public List<Evenement> allEvenements() {
        return evenementRepository.findAll();
    }

    @Override
    public Evenement updateEvenement(Evenement e) {
        return evenementRepository.save(e);
    }

    @Override
    public void deleteEvenement(Long id) {
        evenementRepository.deleteById(id);
    }
}