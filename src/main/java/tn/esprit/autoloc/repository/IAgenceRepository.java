package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // ===== Atelier 8 — keyword 3 : agences ayant un contrat de montant > montant
    // Agence -> vehicules -> reservations -> contrat -> montantTotal ; Distinct évite les doublons
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    // ===== Atelier 8 — JPQL 2 : chiffre d'affaires (somme des contrats) par agence
    @Query("SELECT new tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO(a.idAgence, a.nom, SUM(c.montantTotal)) "
            + "FROM Agence a JOIN a.vehicules v JOIN v.reservations r JOIN r.contrat c "
            + "GROUP BY a.idAgence, a.nom "
            + "ORDER BY SUM(c.montantTotal) DESC")
    List<ChiffreAffairesAgenceDTO> chiffreAffairesParAgence();
}
