package tn.esprit.autolocapi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.sevice.IClientService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/client")
@AllArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @PostMapping("/add")
    public Client ajouterClient(@RequestBody Client client) {
        return clientService.ajouterClient(client);
    }

    @PutMapping("/update")
    public Client modifierClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerClient(@PathVariable Long id) {
        clientService.supprimerClientById(id);
    }

    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }

    @GetMapping("/all")
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    @Operation(summary = "clients dont le nom contient une chaine donnee")
    @GetMapping("/recupererClientsParNom")
    public List<Client> recupererClientsParNom(@RequestParam String nom) {
        return clientService.recupererClientsParNom(nom);
    }

    @Operation(summary = "clients inscrits apres une date donnee")
    @GetMapping("/recupererClientsInscritsApres")
    public List<Client> recupererClientsInscritsApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return clientService.recupererClientsInscritsApres(date);
    }
}
