package tn.esprit.autolocnayssenksissa.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocnayssenksissa.Repository.ReservationRepository;
import tn.esprit.autolocnayssenksissa.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepo;

    @Override
    public Reservation ajouter(Reservation reservation) {
        return reservationRepo.save(reservation);
    }

    @Override
    public List<Reservation> recupererReservations() {
        return reservationRepo.findAll();
    }

    @Override
    public List<Reservation> rechercherDebutApres(LocalDate date) {
        return reservationRepo.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> rechercherDebutEntre(LocalDate debut, LocalDate fin) {
        return reservationRepo.findByDateDebutBetween(debut, fin);
    }
}