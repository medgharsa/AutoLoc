package tn.esprit.autoloc.controllers;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> getAll(){
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getVehiculeById(@PathVariable Long idVehicule){
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteById(@PathVariable Long idVehicule){
        vehiculeService.supprimerVehiculeById(idVehicule);
    }

    // ===== Atelier JPQL =====
    @GetMapping("/getByAgence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence){
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    // ===== Atelier Keywords =====
    // Scénario 1
    @GetMapping("/marque/{marque}")
    public List<Vehicule> rechercherParMarque(@PathVariable String marque){
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 5
    @GetMapping("/marque-contient")
    public List<Vehicule> rechercherParMarqueContenant(@RequestParam String chaine){
        return vehiculeService.rechercherParMarqueContenant(chaine);
    }

    // Scénario 8 (100 DT par défaut)
    @GetMapping("/tarif-superieur")
    public List<Vehicule> rechercherTarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal tarif){
        return vehiculeService.rechercherTarifSuperieur(tarif);
    }

    // Scénario 11
    @GetMapping("/disponibles/marque/{marque}")
    public List<Vehicule> rechercherDisponiblesParMarque(@PathVariable String marque){
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    // Scénario 17
    @GetMapping("/disponibles/tarif-croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant(){
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }
}
