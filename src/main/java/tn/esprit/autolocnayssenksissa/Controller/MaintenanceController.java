package tn.esprit.autolocnayssenksissa.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocnayssenksissa.Service.IMaintenanceService;
import tn.esprit.autolocnayssenksissa.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
@Tag(name = "Maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping
    public Maintenance ajouter(@RequestBody Maintenance maintenance) {
        return maintenanceService.ajouter(maintenance);
    }

    @Operation(summary = "Récupérer toutes les maintenances")
    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceService.recupererMaintenances();
    }

    @Operation(summary = "Maintenances dont la date de fin est avant une date")
    @GetMapping("/fin-avant")
    public List<Maintenance> getFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return maintenanceService.rechercherFinAvant(date);
    }
}