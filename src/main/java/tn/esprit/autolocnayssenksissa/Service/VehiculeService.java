package tn.esprit.autolocnayssenksissa.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocnayssenksissa.Repository.VehiculeRepository;
import tn.esprit.autolocnayssenksissa.domain.CategorieVehicule;
import tn.esprit.autolocnayssenksissa.domain.StatutVehicule;
import tn.esprit.autolocnayssenksissa.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final VehiculeRepository vehiculeRepo;

    // ---------- CRUD ----------

    @Override
    public Vehicule ajouter(Vehicule vehicule) {
        return vehiculeRepo.save(vehicule);
    }

    @Override
    public void supprimerVehicule(long id) {
        vehiculeRepo.deleteById(id);
    }

    @Override
    public Vehicule recupererVehicule(long id) {
        return vehiculeRepo.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> recupererVehicules() {
        return vehiculeRepo.findAll();
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepo.save(v);
    }

    // ---------- Atelier Keywords ----------

    @Override
    public List<Vehicule> rechercherParMarque(String marque) {
        return vehiculeRepo.findByMarque(marque);
    }

    @Override
    public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
        return vehiculeRepo.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
        return vehiculeRepo.findByStatut(statut);
    }

    @Override
    public List<Vehicule> rechercherMarqueContenant(String texte) {
        return vehiculeRepo.findByMarqueContaining(texte);
    }

    @Override
    public List<Vehicule> rechercherModeleCommencantPar(String debut) {
        return vehiculeRepo.findByModeleStartingWith(debut);
    }

    @Override
    public List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> rechercherTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> rechercherTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeRepo.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // ---------- Partie 4 : And / Or ----------

    @Override
    public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
        return vehiculeRepo.findByMarqueAndStatut(marque, statut);
    }

    @Override
    public List<Vehicule> rechercherParCategorieOuCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2) {
        return vehiculeRepo.findByCategorieOrCategorie(categorie1, categorie2);
    }

    @Override
    public List<Vehicule> rechercherParMarqueEtTarifInferieur(String marque, BigDecimal tarif) {
        return vehiculeRepo.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // ---------- Partie 6 : tri ----------

    @Override
    public List<Vehicule> rechercherParStatutTriesParTarifCroissant(StatutVehicule statut) {
        return vehiculeRepo.findByStatutOrderByTarifJournalierAsc(statut);
    }

    @Override
    public List<Vehicule> recupererTousTriesParTarifDecroissant() {
        return vehiculeRepo.findAllByOrderByTarifJournalierDesc();
    }

    // ---------- Atelier JPQL ----------

    // JPQL 1 : véhicules d'une agence donnée
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepo.getVehiculesByAgence(idAgence);
    }
}