package com.example.microservicecommandes.web;

import com.example.microservicecommandes.dao.CommandeRepository;
import com.example.microservicecommandes.entities.Commande;
import com.example.microservicecommandes.feign.ProduitRestClient;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/commandes")
@Api(description = "Gestion des commandes")
public class CommandeController {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ProduitRestClient produitRestClient;

    @ApiOperation(value = "Récupérer toutes les commandes")
    @GetMapping
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    @ApiOperation(value = "Récupérer une commande par son ID avec infos Produit")
    @GetMapping("/{id}")
    public ResponseEntity<?> getCommandeById(@PathVariable Long id) {
        Optional<Commande> commandeOpt = commandeRepository.findById(id);

        if(!commandeOpt.isPresent()) return ResponseEntity.notFound().build();

        Commande commande = commandeOpt.get();

        // Appel au microservice Produit via Feign
        // Si ça échoue, Hystrix renverra le message de fallback
        String infoProduit = produitRestClient.getProduitById(commande.getIdProduit());

        // On retourne un objet simple combiné (juste pour l'affichage JSON)
        return ResponseEntity.ok(new Object() {
            public Long id = commande.getId();
            public String desc = commande.getDescription();
            public Double montant = commande.getMontant();
            public String detailsProduit = infoProduit;
        });
    }

    @ApiOperation(value = "Créer une nouvelle commande")
    @PostMapping
    public Commande createCommande(@RequestBody Commande commande) {
        commande.setDate(LocalDate.now());
        return commandeRepository.save(commande);
    }

    @ApiOperation(value = "Mettre à jour une commande")
    @PutMapping("/{id}")
    public Commande updateCommande(@PathVariable Long id, @RequestBody Commande commandeDetails) {
        Commande commande = commandeRepository.findById(id).orElseThrow(() -> new RuntimeException("Introuvable"));
        commande.setDescription(commandeDetails.getDescription());
        commande.setQuantite(commandeDetails.getQuantite());
        commande.setMontant(commandeDetails.getMontant());
        commande.setIdProduit(commandeDetails.getIdProduit());
        return commandeRepository.save(commande);
    }

    @ApiOperation(value = "Supprimer une commande")
    @DeleteMapping("/{id}")
    public void deleteCommande(@PathVariable Long id) {
        commandeRepository.deleteById(id);
    }
}