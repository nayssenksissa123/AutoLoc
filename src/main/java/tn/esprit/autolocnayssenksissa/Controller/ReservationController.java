package tn.esprit.autolocnayssenksissa.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocnayssenksissa.Service.IReservationService;
import tn.esprit.autolocnayssenksissa.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
@Tag(name = "Réservations")
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(summary = "Ajouter une réservation")
    @PostMapping
    public Reservation ajouter(@RequestBody Reservation reservation) {
        return reservationService.ajouter(reservation);
    }

    @Operation(summary = "Récupérer toutes les réservations")
    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.recupererReservations();
    }

    @Operation(summary = "Réservations dont la date de début est après une date")
    @GetMapping("/debut-apres")
    public List<Reservation> getDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherDebutApres(date);
    }

    @Operation(summary = "Réservations dont la date de début est entre deux dates")
    @GetMapping("/debut-entre")
    public List<Reservation> getDebutEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return reservationService.rechercherDebutEntre(debut, fin);
    }
}