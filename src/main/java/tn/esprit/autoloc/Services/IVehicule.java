package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehicule {

    Vehicule ajouterVehicule(Vehicule v);
    void supprimerVehicule(long idVehicule);
    List<Vehicule> recupererVehicules();
    Set<Vehicule> findVehicules();
    Vehicule recupererVehiculeByid(long idVehicule);
    Vehicule modifierVehicule(Vehicule v);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> recupererVehiculesParMarque(String marque);
    List<Vehicule> recupererVehiculesParMarqueEtModele(String marque, String modele);
    List<Vehicule> recupererVehiculesParMarqueOuCategorie(String marque, CategorieVehicule categorie);
    List<Vehicule> recupererVehiculesTarifInferieurA(BigDecimal tarif);
    List<Vehicule> recupererVehiculesParStatutTriesParTarif(StatutVehicule statut);
    List<Vehicule> recupererVehiculesParVilleAgence(String ville);

    List<Vehicule> getVehiculesByAgence(Long idAgence);
}