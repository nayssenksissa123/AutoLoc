package tn.esprit.autolocnayssenksissa.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocnayssenksissa.Service.IVehiculeService;
import tn.esprit.autolocnayssenksissa.domain.CategorieVehicule;
import tn.esprit.autolocnayssenksissa.domain.StatutVehicule;
import tn.esprit.autolocnayssenksissa.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
@Tag(name = "Véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ---------- CRUD ----------

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule ajouter(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouter(vehicule);
    }

    @Operation(summary = "Récupérer tous les véhicules")
    @GetMapping
    public List<Vehicule> getAll() {
        return vehiculeService.recupererVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par id")
    @GetMapping("/{vehicule-id}")
    public Vehicule getById(@PathVariable("vehicule-id") long id) {
        return vehiculeService.recupererVehicule(id);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping
    public Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{vehicule-id}")
    public void delete(@PathVariable("vehicule-id") long id) {
        vehiculeService.supprimerVehicule(id);
    }

    // ---------- Atelier Keywords ----------

    @Operation(summary = "Rechercher par marque")
    @GetMapping("/marque")
    public List<Vehicule> getByMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(summary = "Rechercher par catégorie")
    @GetMapping("/categorie")
    public List<Vehicule> getByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @Operation(summary = "Rechercher par statut")
    @GetMapping("/statut")
    public List<Vehicule> getByStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    @Operation(summary = "Rechercher les véhicules dont la marque contient un texte")
    @GetMapping("/marque-contient")
    public List<Vehicule> getByMarqueContient(@RequestParam String texte) {
        return vehiculeService.rechercherMarqueContenant(texte);
    }

    @Operation(summary = "Rechercher les véhicules dont le modèle commence par un texte")
    @GetMapping("/modele-commence")
    public List<Vehicule> getByModeleCommence(@RequestParam String debut) {
        return vehiculeService.rechercherModeleCommencantPar(debut);
    }

    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur à une valeur")
    @GetMapping("/tarif-superieur")
    public List<Vehicule> getByTarifSuperieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurA(tarif);
    }

    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à une valeur")
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> getByTarifInferieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifInferieurA(tarif);
    }

    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur ou égal à une valeur")
    @GetMapping("/tarif-superieur-egal")
    public List<Vehicule> getByTarifSuperieurOuEgalA(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurOuEgalA(tarif);
    }

    // ---------- Partie 4 : And / Or ----------

    @Operation(summary = "Rechercher par marque et statut")
    @GetMapping("/marque-statut")
    public List<Vehicule> getByMarqueEtStatut(@RequestParam String marque,
                                              @RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, statut);
    }

    @Operation(summary = "Rechercher par catégorie 1 ou catégorie 2")
    @GetMapping("/categorie-ou")
    public List<Vehicule> getByCategorieOu(@RequestParam CategorieVehicule categorie1,
                                           @RequestParam CategorieVehicule categorie2) {
        return vehiculeService.rechercherParCategorieOuCategorie(categorie1, categorie2);
    }

    @Operation(summary = "Rechercher par marque et tarif inférieur à une valeur")
    @GetMapping("/marque-tarif-inferieur")
    public List<Vehicule> getByMarqueEtTarifInferieur(@RequestParam String marque,
                                                      @RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParMarqueEtTarifInferieur(marque, tarif);
    }

    // ---------- Partie 6 : tri ----------

    @Operation(summary = "Véhicules d'un statut, triés par tarif croissant")
    @GetMapping("/statut-tri-tarif-croissant")
    public List<Vehicule> getByStatutTrieParTarifCroissant(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatutTriesParTarifCroissant(statut);
    }

    @Operation(summary = "Tous les véhicules, triés par tarif décroissant")
    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> getAllTriesParTarifDecroissant() {
        return vehiculeService.recupererTousTriesParTarifDecroissant();
    }

    // ---------- Atelier JPQL ----------

    @Operation(summary = "Véhicules d'une agence")
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}