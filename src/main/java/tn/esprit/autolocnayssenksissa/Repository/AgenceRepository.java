package tn.esprit.autolocnayssenksissa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocnayssenksissa.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Scénario 4 : agences situées dans une ville donnée
    List<Agence> findByVille(String ville);

    // Scénario 7 : agences dont l'adresse se termine par une chaîne
    List<Agence> findByAdresseEndingWith(String fin);
}