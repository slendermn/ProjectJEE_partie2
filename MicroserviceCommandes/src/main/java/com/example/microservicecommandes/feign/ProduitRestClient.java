package com.example.microservicecommandes.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// name = nom du service déclaré dans Eureka
// fallback = la classe à utiliser si le service est en panne ou trop lent
@FeignClient(name = "microservice-produits", fallback = ProduitFallback.class)
public interface ProduitRestClient {

    @GetMapping("/produits/{id}")
    String getProduitById(@PathVariable("id") Long id);
}

// Implémentation du Fallback (Hystrix)
@Component
class ProduitFallback implements ProduitRestClient {
    @Override
    public String getProduitById(Long id) {
        return "⚠️ Produit indisponible (Service Produit HS ou Timeout)";
    }
}