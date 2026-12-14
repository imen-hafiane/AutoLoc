package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.web.dto.ClientReservationsDTO;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Atelier 7 : réservation aux dates données sans contrat
    Optional<Reservation> findFirstByDateDebutAndDateFinAndContratIsNull(LocalDate dateDebut, LocalDate dateFin);

    // Scheduler
    List<Reservation> findByContratIsNotNullAndDateFinBetween(LocalDate debut, LocalDate fin);

    List<Reservation> findByDateFinBeforeAndStatut(LocalDate date, StatutReservation statut);

    // ===== Atelier 8 — keyword 2 :
    // réservations d'un client pour un véhicule, date de fin entre deux dates, triées par date de fin décroissante
    List<Reservation> findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
            Long idClient, Long idVehicule, LocalDate debut, LocalDate fin);

    // ===== Atelier 8 — JPQL 4 : top clients par nombre de réservations (projection DTO)
    // JPQL n'a pas de LIMIT : on limite à 5 avec un Pageable (PageRequest.of(0, 5))
    @Query("SELECT new tn.esprit.autoloc.web.dto.ClientReservationsDTO(c.idClient, c.nom, c.prenom, COUNT(r)) "
            + "FROM Reservation r JOIN r.client c "
            + "GROUP BY c.idClient, c.nom, c.prenom "
            + "ORDER BY COUNT(r) DESC")
    List<ClientReservationsDTO> topClientsParReservations(Pageable pageable);
}
