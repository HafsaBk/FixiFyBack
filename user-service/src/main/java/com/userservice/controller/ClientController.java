package com.userservice.controller;

import com.userservice.entity.Client;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.ClientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Client not found with id " + id));
    }

    // Exemples de recherche par nom ou prénom si tu ajoutes ces méthodes dans le repository
    @GetMapping("/by-nom")
    public List<Client> getClientsByNom(@RequestParam String nom) {
        return clientRepository.findByNom(nom);
    }

    @GetMapping("/by-prenom")
    public List<Client> getClientsByPrenom(@RequestParam String prenom) {
        return clientRepository.findByPrenom(prenom);
    }

    @PostMapping
    public Client createClient(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client clientDetails) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Client not found with id " + id));
        client.setNom(clientDetails.getNom());
        client.setPrenom(clientDetails.getPrenom());
        // ... mets à jour d'autres champs si nécessaire
        return clientRepository.save(client);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClient(@PathVariable Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Client not found with id " + id));
        clientRepository.delete(client);
        return ResponseEntity.ok().build();
    }
}