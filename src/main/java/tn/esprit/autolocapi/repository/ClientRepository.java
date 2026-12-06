package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client,Long> {

    List<Client> findByNomContaining(String nom);

    List<Client> findByDateInscriptionAfter(LocalDate date);
}
