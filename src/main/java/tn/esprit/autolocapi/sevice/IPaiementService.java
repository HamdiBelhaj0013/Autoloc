package tn.esprit.autolocapi.sevice;

import tn.esprit.autolocapi.domain.Paiement;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement paiement);
    void supprimerPaiementById(Long id);
    Paiement modifierPaiement(Paiement paiement);
    Paiement getPaiementById(Long id);
    List<Paiement> getAllPaiements();
    BigDecimal totalPaiementsEntreDates(LocalDate debut, LocalDate fin);
}
