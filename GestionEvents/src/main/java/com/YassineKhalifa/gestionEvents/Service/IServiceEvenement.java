package com.YassineKhalifa.gestionEvents.Service;

import com.YassineKhalifa.gestionEvents.Entity.Evenement;
import jakarta.persistence.Entity;

import java.util.List;
public interface IServiceEvenement {
    Evenement createEvenement(Evenement e);
    Evenement findEvenementById(Long id);
    List<Evenement> allEvenements();
    Evenement updateEvenement(Evenement e);
    void deleteEvenement(Long id);
}