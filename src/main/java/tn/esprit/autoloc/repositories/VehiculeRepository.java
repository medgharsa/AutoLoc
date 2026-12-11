package tn.esprit.autoloc.repositories;

import tn.esprit.autoloc.entities.StatutVehicule;

import java.math.BigDecimal;

import java.util.List;

import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Vehicule;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Atelier JPQL =====
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // ===== Atelier Keywords (méthodes dérivées) =====
    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : marque contenant une chaîne
    List<Vehicule> findByMarqueContaining(String chaine);

    // Scénario 8 : tarif journalier supérieur à une valeur (100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : véhicules d'un statut triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}
