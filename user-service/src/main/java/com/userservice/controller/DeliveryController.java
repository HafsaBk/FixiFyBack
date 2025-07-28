package com.userservice.controller;

import com.userservice.entity.Delivery;
import com.userservice.exception.UserNotFoundException;
import com.userservice.repository.DeliveryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {
    private final DeliveryRepository deliveryRepository;

    public DeliveryController(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    @GetMapping
    public List<Delivery> getAllDeliveries() {
        return deliveryRepository.findAll();
    }

    @GetMapping("/{id}")
    public Delivery getDeliveryById(@PathVariable Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Delivery not found with id " + id));
    }

    @GetMapping("/by-nom")
    public List<Delivery> getDeliveriesByNom(@RequestParam String nom) {
        return deliveryRepository.findByNom(nom);
    }

    @GetMapping("/by-prenom")
    public List<Delivery> getDeliveriesByPrenom(@RequestParam String prenom) {
        return deliveryRepository.findByPrenom(prenom);
    }

    @PostMapping
    public Delivery createDelivery(@RequestBody Delivery delivery) {
        return deliveryRepository.save(delivery);
    }

    @PutMapping("/{id}")
    public Delivery updateDelivery(@PathVariable Long id, @RequestBody Delivery deliveryDetails) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Delivery not found with id " + id));
        delivery.setNom(deliveryDetails.getNom());
        delivery.setPrenom(deliveryDetails.getPrenom());
        // ... mets à jour d'autres champs si nécessaire
        return deliveryRepository.save(delivery);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDelivery(@PathVariable Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Delivery not found with id " + id));
        deliveryRepository.delete(delivery);
        return ResponseEntity.ok().build();
    }
}