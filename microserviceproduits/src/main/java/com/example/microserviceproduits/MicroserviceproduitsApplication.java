package com.example.microserviceproduits;

import com.example.microserviceproduits.dao.ProduitRepository;
import com.example.microserviceproduits.entities.Produit;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroserviceproduitsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroserviceproduitsApplication.class, args);
    }

    // Ce code s'exécute au démarrage pour remplir la base
    @Bean
    CommandLineRunner start(ProduitRepository produitRepository) {
        return args -> {
            produitRepository.save(new Produit(null, "iPhone 15", 1200.00, 10));
            produitRepository.save(new Produit(null, "Samsung Galaxy S24", 1100.00, 15));
            produitRepository.save(new Produit(null, "MacBook Pro", 2500.00, 5));
            produitRepository.save(new Produit(null, "Souris Logitech", 50.00, 100));

            // Pour vérifier dans la console que ça marche
            produitRepository.findAll().forEach(p -> {
                System.out.println("Produit ajouté : " + p.getDesignation());
            });
        };
    }
}