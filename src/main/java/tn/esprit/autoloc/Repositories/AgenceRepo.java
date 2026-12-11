package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Agence;

import java.util.List;

@Repository
public interface AgenceRepo extends JpaRepository<Agence,Long> {

    // JPQL : nombre de véhicules de chaque agence (LEFT JOIN pour garder les agences sans véhicule)
    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
