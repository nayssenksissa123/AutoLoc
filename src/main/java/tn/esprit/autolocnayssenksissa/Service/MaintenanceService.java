package tn.esprit.autolocnayssenksissa.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocnayssenksissa.Repository.MaintenanceRepository;
import tn.esprit.autolocnayssenksissa.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService implements IMaintenanceService {

    private final MaintenanceRepository maintenanceRepo;

    @Override
    public Maintenance ajouter(Maintenance maintenance) {
        return maintenanceRepo.save(maintenance);
    }

    @Override
    public List<Maintenance> recupererMaintenances() {
        return maintenanceRepo.findAll();
    }

    @Override
    public List<Maintenance> rechercherFinAvant(LocalDate date) {
        return maintenanceRepo.findByDateFinBefore(date);
    }
}