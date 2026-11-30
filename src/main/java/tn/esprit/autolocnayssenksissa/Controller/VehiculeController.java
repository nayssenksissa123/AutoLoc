package tn.esprit.autolocnayssenksissa.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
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
@Tag(name = "Véhicules", description = "CRUD des véhicules")
public class VehiculeController {

    IVehiculeService vehiculeService;

    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste retournée")
    @GetMapping()
    public List<Vehicule> getVehicules() {
        return vehiculeService.recupererVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par id")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable", content = @Content)
    @GetMapping("/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.recupererVehicule(vehiculeId);
    }

    @Operation(summary = "Ajouter un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Requête invalide", content = @Content)
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping()
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouter(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.supprimerVehicule(vehiculeId);
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "400", description = "Requête invalide", content = @Content)
    @PutMapping()
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    // ===== Atelier Keywords =====

    @Operation(summary = "Rechercher les véhicules par marque")
    @GetMapping("/marque")
    public List<Vehicule> getByMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(summary = "Rechercher les véhicules par catégorie")
    @GetMapping("/categorie")
    public List<Vehicule> getByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @Operation(summary = "Rechercher les véhicules par statut")
    @GetMapping("/statut")
    public List<Vehicule> getByStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne")
    @GetMapping("/marque-contient")
    public List<Vehicule> getByMarqueContenant(@RequestParam String texte) {
        return vehiculeService.rechercherMarqueContenant(texte);
    }

    @Operation(summary = "Rechercher les véhicules dont le modèle commence par une chaîne")
    @GetMapping("/modele-commence")
    public List<Vehicule> getByModeleCommencantPar(@RequestParam String debut) {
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
}