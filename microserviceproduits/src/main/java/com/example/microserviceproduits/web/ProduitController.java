package com.example.microserviceproduits.web;

import com.example.microserviceproduits.dao.ProduitRepository;
import com.example.microserviceproduits.entities.Produit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepository;

    // Récupérer tous les produits
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // Récupérer un produit par ID
    @GetMapping("/{id}")
    public Produit getProduitById(@PathVariable Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable avec ID: " + id));
    }

    // Ajouter un produit (Optionnel, utile pour tester)
    @PostMapping
    public Produit saveProduit(@RequestBody Produit produit) {
        return produitRepository.save(produit);
    }
}