package tn.esprit.autolocapi.sevice;

import tn.esprit.autolocapi.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    void supprimerVehiculeById(Long id);
    Vehicule modifierVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> recupererParModele (String m);
    List<Vehicule> recupererParVilleTriesParTarif(String ville);
    List<Vehicule> recupererVehiculesJamaisReserves();
}
