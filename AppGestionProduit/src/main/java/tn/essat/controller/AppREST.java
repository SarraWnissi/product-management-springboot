package tn.essat.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tn.essat.dao.IProduit;
import tn.essat.model.Produit;

@RestController

@CrossOrigin("*") // utile pour tester avec Angular ou Postman
public class AppREST {

    @Autowired
    private IProduit dao;

    
    @GetMapping("/produits")
    public List<Produit> getAllProduits() {
        return dao.findAll();
    }

   
    @PostMapping("/addProduit")
    public Produit addProduit(@RequestBody Produit p) {
        return dao.save(p);
    }

   
    @DeleteMapping("/deleteProduit/{id}")
    public void deleteProduit(@PathVariable Integer id) {
        dao.deleteById(id);
    }
}