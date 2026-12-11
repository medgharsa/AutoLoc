package tn.esprit.autoloc.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Agence;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // ===== Atelier JPQL : [nom agence, nombre de véhicules] =====
    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
