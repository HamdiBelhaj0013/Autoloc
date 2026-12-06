package tn.esprit.autolocapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.sevice.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/vehicule")
@AllArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/add")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/update")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehiculeById(id);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping("/all")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/recupererVehiculesParModele/{m}")
    public List<Vehicule> recupererVehiculesParModele(@PathVariable String m) {
        return vehiculeService.recupererParModele(m);
    }

    @Operation(summary = "vehicules d'une ville tries par tarif journalier croissant")
    @GetMapping("/recupererVehiculesParVilleTriesParTarif")
    public List<Vehicule> recupererVehiculesParVilleTriesParTarif(@RequestParam String ville) {
        return vehiculeService.recupererParVilleTriesParTarif(ville);
    }

    @Operation(summary = "vehicules jamais reserves (sous-requete NOT IN)")
    @GetMapping("/recupererVehiculesJamaisReserves")
    public List<Vehicule> recupererVehiculesJamaisReserves() {
        return vehiculeService.recupererVehiculesJamaisReserves();
    }
}