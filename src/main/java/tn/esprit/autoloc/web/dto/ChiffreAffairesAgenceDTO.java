package tn.esprit.autoloc.web.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Projection JPQL "SELECT new ..." : le constructeur doit correspondre exactement à l'ordre et aux types du SELECT
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChiffreAffairesAgenceDTO {

    private Long idAgence;

    private String nomAgence;

    private BigDecimal chiffreAffaires;
}
