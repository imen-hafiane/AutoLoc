package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    // Atelier 7
    List<Contrat> findByDateSignature(LocalDate dateSignature);

    // ===== Atelier 8 — keyword 1 : contrats d'un client (Contrat -> reservation -> client)
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    // ===== Atelier 8 — JPQL 3 : contrats dont la réservation se termine entre aujourd'hui et la date limite
    @Query("SELECT c FROM Contrat c JOIN c.reservation r "
            + "WHERE r.dateFin >= CURRENT_DATE AND r.dateFin <= :dateLimite "
            + "ORDER BY r.dateFin")
    List<Contrat> contratsArrivantAEcheance(@Param("dateLimite") LocalDate dateLimite);
}
