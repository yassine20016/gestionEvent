package com.YassineKhalifa.gestionEvents.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Evenement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private LocalDate date;
    private String lieu;

    @ManyToOne
    @JoinColumn(name = "organisateur_id")
    private Organisateur organisateur;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "evenement_type_evenement",
            joinColumns = @JoinColumn(name = "evenement_id"),
            inverseJoinColumns = @JoinColumn(name = "type_evenement_id")
    )
    private Set<TypeEvenement> types = new HashSet<>();
    public Evenement() {
    }
    public Evenement(String titre, String description, LocalDate date, String lieu) {
        this.titre = titre;
        this.description = description;
        this.date = date;
        this.lieu = lieu;
    }

    // ---------- GETTERS & SETTERS ----------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public Organisateur getOrganisateur() {
        return organisateur;
    }

    public void setOrganisateur(Organisateur organisateur) {
        this.organisateur = organisateur;
    }

    public Set<TypeEvenement> getTypes() {
        return types;
    }

    public void setTypes(Set<TypeEvenement> types) {
        this.types = types;
    }
}
