package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Projection JPQL "SELECT new ..." : COUNT() renvoie un Long
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientReservationsDTO {

    private Long idClient;

    private String nom;

    private String prenom;

    private Long nbReservations;
}
