package tn.esprit.autoloc.repositories;

import java.util.List;

import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ===== Atelier JPQL =====
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);
}
