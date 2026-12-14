package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Atelier 7
    Optional<Vehicule> findByImmatriculation(String immatriculation);

    // ===== Atelier 8 — JPQL 1 : véhicules disponibles (ville, catégorie, période)
    // sous-requête : on exclut les véhicules ayant une réservation (non annulée) qui chevauche la période
    // chevauchement : la réservation commence avant la fin demandée ET finit après le début demandé
    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.agence.ville = :ville "
            + "AND v.categorie = :categorie "
            + "AND v.statut <> tn.esprit.autoloc.domain.StatutVehicule.MAINTENANCE "
            + "AND NOT EXISTS ("
            + "   SELECT r FROM Reservation r "
            + "   WHERE r.vehicule = v "
            + "   AND r.statut <> tn.esprit.autoloc.domain.StatutReservation.ANNULEE "
            + "   AND r.dateDebut <= :dateFin AND r.dateFin >= :dateDebut)")
    List<Vehicule> vehiculesDisponibles(@Param("ville") String ville,
                                        @Param("categorie") CategorieVehicule categorie,
                                        @Param("dateDebut") LocalDate dateDebut,
                                        @Param("dateFin") LocalDate dateFin);
}
