package com.YassineKhalifa.gestionEvents;

import com.YassineKhalifa.gestionEvents.Entity.Evenement;
import com.YassineKhalifa.gestionEvents.Entity.Organisateur;
import com.YassineKhalifa.gestionEvents.Entity.TypeEvenement;
import com.YassineKhalifa.gestionEvents.Repository.EvenementRepository;
import com.YassineKhalifa.gestionEvents.Repository.OrganisateurRepository;
import com.YassineKhalifa.gestionEvents.Repository.TypeEvenementRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class GestionEventsApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionEventsApplication.class, args);
    }
/*
    @Bean
    CommandLineRunner initDonneesDemo(
            EvenementRepository evenementRepository,
            OrganisateurRepository organisateurRepository,
            TypeEvenementRepository typeEvenementRepository) {

        return args -> {
            TypeEvenement typeMariage = new TypeEvenement("Mariage");
            TypeEvenement typeConcert = new TypeEvenement("Concert");
            TypeEvenement typeAnniversaire = new TypeEvenement("Anniversaire");
            TypeEvenement typeMarche = new TypeEvenement("Marché Artisanal");
            TypeEvenement typeExterieur = new TypeEvenement("En extérieur");
            TypeEvenement typeGratuit = new TypeEvenement("Gratuit");

            typeEvenementRepository.save(typeMariage);
            typeEvenementRepository.save(typeConcert);
            typeEvenementRepository.save(typeAnniversaire);
            typeEvenementRepository.save(typeMarche);
            typeEvenementRepository.save(typeExterieur);
            typeEvenementRepository.save(typeGratuit);

            // 🔸 Étape 2 : Créer des ORGANISATEURS (avec photos)
            Organisateur org1 = new Organisateur("yassine khalifa", "yassinekhalifa@email.com");
            Organisateur org2 = new Organisateur("kenza chaari", "kenzachaari@email.com");;
            Organisateur org3 = new Organisateur("Leila Cherif", "leila.cherif@email.com");

            organisateurRepository.save(org1);
            organisateurRepository.save(org2);
            organisateurRepository.save(org3);

            // 🔸 Étape 3 : Créer des ÉVÉNEMENTS
            Evenement e1 = new Evenement("Mariage Youssef & Salma", "Mariage traditionnel marocain", LocalDate.of(2025, 7, 12), "Villa Andalous, Marrakech");
            e1.setOrganisateur(org1);
            e1.getTypes().add(typeMariage);
            e1.getTypes().add(typeExterieur);

            Evenement e2 = new Evenement("Festival Gnaoua 2025", "Festival de musique gnaoua", LocalDate.of(2025, 6, 20), "Place Jemaa el-Fna, Marrakech");
            e2.setOrganisateur(org2);
            e2.getTypes().add(typeConcert);
            e2.getTypes().add(typeExterieur);
            e2.getTypes().add(typeGratuit);

            Evenement e3 = new Evenement("Anniversaire M. Rachid", "Fête pour ses 50 ans", LocalDate.of(2025, 5, 30), "Hôtel Royal, Casablanca");
            e3.setOrganisateur(org3);
            e3.getTypes().add(typeAnniversaire);

            Evenement e4 = new Evenement("Marché du Terroir", "Produits locaux et artisanaux", LocalDate.of(2025, 4, 15), "Parc de la Ligue Arabe, Rabat");
            e4.setOrganisateur(org1);
            e4.getTypes().add(typeMarche);
            e4.getTypes().add(typeGratuit);

            // 🔸 Sauvegarder les événements
            evenementRepository.save(e1);
            evenementRepository.save(e2);
            evenementRepository.save(e3);
            evenementRepository.save(e4);

            // 🔸 Afficher dans la console
            System.out.println("\n✅ Données de démo chargées :\n");
            evenementRepository.findAll().forEach(e ->
                    System.out.println("• " + e.getTitre() + " → " + e.getTypes().size() + " type(s)")
            );
        };
    }
 */
}