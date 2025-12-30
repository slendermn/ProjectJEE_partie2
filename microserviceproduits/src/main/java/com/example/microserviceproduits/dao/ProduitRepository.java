package com.example.microserviceproduits.dao;

import com.example.microserviceproduits.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}