package tn.esprit.autolocnayssenksissa.Service;

import tn.esprit.autolocnayssenksissa.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation ajouter(Reservation reservation);

    List<Reservation> recupererReservations();

    // Scénario 14
    List<Reservation> rechercherDebutApres(LocalDate date);

    // Scénario 16
    List<Reservation> rechercherDebutEntre(LocalDate debut, LocalDate fin);
}