package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepo extends JpaRepository<Reservation,Long> {

    // Between : WHERE date_debut BETWEEN ? AND ?
    List<Reservation> findByDateDebutBetween(LocalDate debut, LocalDate fin);
}
