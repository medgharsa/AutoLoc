package tn.esprit.autoloc.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // ===== Atelier JPQL : [nom, prénom, nombre de réservations] =====
    @Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
