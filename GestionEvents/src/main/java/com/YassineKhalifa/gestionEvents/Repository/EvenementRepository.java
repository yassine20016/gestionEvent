package com.YassineKhalifa.gestionEvents.Repository;

import com.YassineKhalifa.gestionEvents.Entity.Evenement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EvenementRepository extends JpaRepository<Evenement, Long> {}
