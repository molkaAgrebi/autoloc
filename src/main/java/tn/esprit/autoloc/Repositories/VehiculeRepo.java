package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepo extends JpaRepository<Vehicule,Long> {

    // WHERE marque = ?
    List<Vehicule> findByMarque(String marque);

    // And : WHERE marque = ? AND modele = ?
    List<Vehicule> findByMarqueAndModele(String marque, String modele);

    // Or : WHERE marque = ? OR categorie = ?
    List<Vehicule> findByMarqueOrCategorie(String marque, CategorieVehicule categorie);

    // LessThan : WHERE tarif_journalier < ?
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // OrderBy : WHERE statut = ? ORDER BY tarif_journalier ASC
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Relation (_) : jointure avec agence, WHERE agence.ville = ?
    List<Vehicule> findByAgence_Ville(String ville);

    // JPQL : véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);
}
