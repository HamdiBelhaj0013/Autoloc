package tn.esprit.autolocapi.config;

import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.*;
import tn.esprit.autolocapi.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Jeu de donnees de test pour l'atelier Spring Data JPA.
 * Idempotent : ne cree que ce qui manque et ne modifie jamais les donnees existantes.
 */
@Component
@AllArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final ReservationRepository reservationRepository;
    private final ContratRepository contratRepository;
    private final PaiementRepository paiementRepository;

    @Override
    @Transactional
    public void run(String... args) {
        // Marqueur : si ce vehicule existe, le jeu de donnees a deja ete charge
        boolean dejaCharge = vehiculeRepository.findAll().stream()
                .anyMatch(v -> "501TUN 1001".equals(v.getImmatriculation()));
        if (dejaCharge) {
            return;
        }

        Agence tunis = agence("AutoLoc Tunis Centre", "TUNIS", "Avenue Habib Bourguiba, Tunis 1000", "71223344");
        Agence sousse = agence("AutoLoc Sousse Centre", "SOUSSE", "Boulevard 14 Janvier, Sousse 4000", "73223344");
        Agence sfax = agence("AutoLoc Sfax Centre", "SFAX", "Avenue Hedi Chaker, Sfax 3000", "74223344");

        Vehicule kia = vehicule("222TUN 7788", "Kia", "Sportage", CategorieVehicule.SUV, "150.00", sfax);
        Vehicule p208 = vehicule("333TUN 1122", "Peugeot", "208", CategorieVehicule.CITADINE, "80.00", sousse);
        Vehicule clio = vehicule("444TUN 3344", "Renault", "Clio", CategorieVehicule.CITADINE, "85.00", sousse);
        vehicule("601TUN 2001", "Hyundai", "i10", CategorieVehicule.CITADINE, "70.00", sousse);
        Vehicule p301 = vehicule("501TUN 1001", "Peugeot", "301", CategorieVehicule.BERLINE, "95.00", tunis);
        vehicule("502TUN 1002", "Citroen", "C3", CategorieVehicule.CITADINE, "75.00", tunis);
        vehicule("503TUN 1003", "Peugeot", "3008", CategorieVehicule.SUV, "160.00", tunis);
        Vehicule duster = vehicule("701TUN 3001", "Dacia", "Duster", CategorieVehicule.SUV, "110.00", sfax);
        vehicule("702TUN 3002", "Fiat", "Doblo", CategorieVehicule.UTILITAIRE, "100.00", sfax);

        Client hamdi = client("Belhaj", "Hamdi", "h.belhaj@gmail.com", "+21698111222", "PC-2019-110001", "2026-11-19");
        Client sara = client("Trabelsi", "Sara", "sara.trabelsi@autoloc.tn", "+21697222333", "PC-2020-220002", "2026-09-15");
        Client ahmed = client("Ben Ali", "Ahmed", "ahmed.benali@autoloc.tn", "+21696333444", "PC-2018-330003", "2026-10-02");
        Client yasmine = client("Gharbi", "Yasmine", "yasmine.gharbi@autoloc.tn", "+21695444555", "PC-2021-440004", "2026-11-28");

        Reservation rHamdi = reservationRepository.findAll().stream()
                .filter(r -> r.getClient().getIdClient().equals(hamdi.getIdClient())
                        && r.getVehicule().getIdVehicule().equals(kia.getIdVehicule()))
                .findFirst()
                .orElseGet(() -> reservation(hamdi, kia, "2026-12-01", "2026-12-08", StatutReservation.CONFIRMEE));
        Reservation rSara = reservation(sara, p208, "2026-12-05", "2026-12-10", StatutReservation.CONFIRMEE);
        Reservation rAhmed = reservation(ahmed, clio, "2026-11-20", "2026-11-25", StatutReservation.TERMINEE);
        reservation(yasmine, p301, "2026-12-15", "2026-12-20", StatutReservation.EN_ATTENTE);
        Reservation rDuster = reservation(sara, duster, "2026-10-10", "2026-10-15", StatutReservation.TERMINEE);

        Contrat cHamdi = contrat(rHamdi, "2026-12-01", "1050.00");
        Contrat cSara = contrat(rSara, "2026-12-05", "400.00");
        Contrat cAhmed = contrat(rAhmed, "2026-11-20", "425.00");
        Contrat cDuster = contrat(rDuster, "2026-10-10", "550.00");

        paiement(cHamdi, "500.00", "2026-12-01", ModePaiement.CARTE);
        paiement(cHamdi, "550.00", "2026-12-03", ModePaiement.VIREMENT);
        paiement(cSara, "400.00", "2026-12-05", ModePaiement.CARTE);
        paiement(cAhmed, "425.00", "2026-11-20", ModePaiement.CARTE);
        paiement(cDuster, "550.00", "2026-10-10", ModePaiement.ESPECES);
    }

    private Agence agence(String nom, String ville, String adresse, String telephone) {
        return agenceRepository.findAll().stream()
                .filter(a -> nom.equals(a.getNom()))
                .findFirst()
                .orElseGet(() -> {
                    Agence a = new Agence();
                    a.setNom(nom);
                    a.setVille(ville);
                    a.setAdresse(adresse);
                    a.setTelephone(telephone);
                    return agenceRepository.save(a);
                });
    }

    private Vehicule vehicule(String immat, String marque, String modele, CategorieVehicule cat,
                              String tarif, Agence agence) {
        return vehiculeRepository.findAll().stream()
                .filter(v -> immat.equals(v.getImmatriculation()))
                .findFirst()
                .orElseGet(() -> {
                    Vehicule v = new Vehicule();
                    v.setImmatriculation(immat);
                    v.setMarque(marque);
                    v.setModele(modele);
                    v.setCategorie(cat);
                    v.setTarifJournalier(new BigDecimal(tarif));
                    v.setStatut(StatutVehicule.DISPONIBLE);
                    v.setAgence(agence);
                    return vehiculeRepository.save(v);
                });
    }

    private Client client(String nom, String prenom, String email, String tel, String permis, String inscription) {
        return clientRepository.findAll().stream()
                .filter(c -> email.equals(c.getEmail()))
                .findFirst()
                .orElseGet(() -> {
                    Client c = new Client();
                    c.setNom(nom);
                    c.setPrenom(prenom);
                    c.setEmail(email);
                    c.setTelephone(tel);
                    c.setNumPermis(permis);
                    c.setDateInscription(LocalDate.parse(inscription));
                    return clientRepository.save(c);
                });
    }

    private Reservation reservation(Client client, Vehicule vehicule, String debut, String fin, StatutReservation statut) {
        Reservation r = new Reservation();
        r.setClient(client);
        r.setVehicule(vehicule);
        r.setDateDebut(LocalDate.parse(debut));
        r.setDateFin(LocalDate.parse(fin));
        r.setStatut(statut);
        return reservationRepository.save(r);
    }

    private Contrat contrat(Reservation reservation, String dateSignature, String montant) {
        Contrat c = new Contrat();
        c.setReservation(reservation);
        c.setDateSignature(LocalDate.parse(dateSignature));
        c.setMontantTotal(new BigDecimal(montant));
        c.setValide(true);
        return contratRepository.save(c);
    }

    private void paiement(Contrat contrat, String montant, String date, ModePaiement mode) {
        Paiement p = new Paiement();
        p.setContrat(contrat);
        p.setMontant(new BigDecimal(montant));
        p.setDatePaiement(LocalDate.parse(date));
        p.setModePaiement(mode);
        paiementRepository.save(p);
    }
}
