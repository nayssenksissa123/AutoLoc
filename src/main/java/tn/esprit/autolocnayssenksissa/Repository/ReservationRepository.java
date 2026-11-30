package tn.esprit.autolocnayssenksissa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocnayssenksissa.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Scénario 14 : réservations dont la date de début est après une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // Scénario 16 : réservations dont la date de début est entre deux dates
    List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin);
}