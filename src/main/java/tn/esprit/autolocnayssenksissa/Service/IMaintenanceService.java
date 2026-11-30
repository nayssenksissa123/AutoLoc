package tn.esprit.autolocnayssenksissa.Service;

import tn.esprit.autolocnayssenksissa.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {

    Maintenance ajouter(Maintenance maintenance);

    List<Maintenance> recupererMaintenances();

    // Scénario 15
    List<Maintenance> rechercherFinAvant(LocalDate date);
}