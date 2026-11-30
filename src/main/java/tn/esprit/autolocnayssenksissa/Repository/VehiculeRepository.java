package tn.esprit.autolocnayssenksissa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocnayssenksissa.domain.CategorieVehicule;
import tn.esprit.autolocnayssenksissa.domain.StatutVehicule;
import tn.esprit.autolocnayssenksissa.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : véhicules d'une catégorie donnée
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : véhicules ayant un statut donné
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5 : marque qui contient une chaîne
    List<Vehicule> findByMarqueContaining(String texte);

    // Scénario 6 : modèle qui commence par une chaîne
    List<Vehicule> findByModeleStartingWith(String debut);

    // Scénario 8 : tarif strictement supérieur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 9 : tarif strictement inférieur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // Scénario 10 : tarif supérieur ou égal
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
}