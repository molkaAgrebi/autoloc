package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Client;

import java.util.List;

@Repository
public interface ClientRepo extends JpaRepository<Client,Long> {

    // Containing : WHERE nom LIKE %?%
    List<Client> findByNomContaining(String nom);

    // JPQL : nombre de réservations effectuées par chaque client (LEFT JOIN pour garder les clients sans réservation)
    @Query("SELECT c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
