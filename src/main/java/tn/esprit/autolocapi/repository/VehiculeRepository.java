package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.*;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    List<Vehicule> findByModeleStartingWithIgnoreCase(String modele);

    List<Vehicule> findByAgenceVilleOrderByTarifJournalierAsc(String ville);

    @Query("SELECT v FROM Vehicule v WHERE v.idVehicule NOT IN (SELECT r.vehicule.idVehicule FROM Reservation r)")
    List<Vehicule> vehiculesJamaisReserves();
}