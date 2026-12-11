package tn.esprit.autoloc.services;

import java.math.BigDecimal;

import tn.esprit.autoloc.entities.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule modifierVehicule(Vehicule vehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(long idVehicule);
    void supprimerVehiculeById(long idVehicule);

    // JPQL
    List<Vehicule> getVehiculesByAgence(Long idAgence);

    // Keywords
    List<Vehicule> rechercherParMarque(String marque);                 // scénario 1
    List<Vehicule> rechercherParMarqueContenant(String chaine);        // scénario 5
    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);         // scénario 8
    List<Vehicule> rechercherDisponiblesParMarque(String marque);      // scénario 11
    List<Vehicule> rechercherDisponiblesParTarifCroissant();           // scénario 17
}
