package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Reservation;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IReservation {

    Reservation ajouterReservation(Reservation r);
    void supprimerReservation(long idReservation);
    List<Reservation> recupererReservations();
    Set<Reservation> findReservations();
    Reservation recupererReservationByid(long idReservation);
    Reservation modifierReservation(Reservation r);

    List<Reservation> recupererReservationsEntreDates(LocalDate debut, LocalDate fin);

    List<Reservation> getReservationsByClient(Long idClient);
}