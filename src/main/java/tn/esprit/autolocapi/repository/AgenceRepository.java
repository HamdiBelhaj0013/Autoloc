package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autolocapi.dto.AgenceVehiculeCountDTO;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence,Long> {

    @Query("SELECT new tn.esprit.autolocapi.dto.AgenceVehiculeCountDTO(a.nom, COUNT(v)) " +
           "FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<AgenceVehiculeCountDTO> nombreVehiculesParAgence();
}
