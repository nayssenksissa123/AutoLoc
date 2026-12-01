package tn.esprit.autolocnayssenksissa.Service;

import tn.esprit.autolocnayssenksissa.domain.CategorieVehicule;
import tn.esprit.autolocnayssenksissa.domain.StatutVehicule;
import tn.esprit.autolocnayssenksissa.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule ajouter(Vehicule vehicule);

    void supprimerVehicule(long id);

    Vehicule recupererVehicule(long id);

    List<Vehicule> recupererVehicules();

    Vehicule updateVehicule(Vehicule v);

    // ===== Atelier Keywords =====

    List<Vehicule> rechercherParMarque(String marque);

    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);

    List<Vehicule> rechercherParStatut(StatutVehicule statut);

    List<Vehicule> rechercherMarqueContenant(String texte);

    List<Vehicule> rechercherModeleCommencantPar(String debut);

    List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif);

    List<Vehicule> rechercherTarifInferieurA(BigDecimal tarif);

    List<Vehicule> rechercherTarifSuperieurOuEgalA(BigDecimal tarif);

    // ===== Partie 4 : And / Or =====

    List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);

    List<Vehicule> rechercherParCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif);

    // ===== Partie 6 : tri =====

    List<Vehicule> rechercherParStatutTriesParTarifCroissant(StatutVehicule statut);

    List<Vehicule> recupererTousTriesParTarifDecroissant();

    // ===== Atelier JPQL =====

    // JPQL 1 : véhicules d'une agence donnée
    List<Vehicule> getVehiculesByAgence(Long idAgence);
}