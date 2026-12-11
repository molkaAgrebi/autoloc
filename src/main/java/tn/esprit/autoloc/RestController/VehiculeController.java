package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.CategorieVehicule;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicule")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehicule iVehicule;

    @PostMapping("/addVehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.ajouterVehicule(vehicule);
    }

    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.modifierVehicule(vehicule);
    }

    @DeleteMapping("/deleteVehicule/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        iVehicule.supprimerVehicule(id);
    }

    @GetMapping("/getAllVehicules")
    public List<Vehicule> getAllVehicules() {
        return iVehicule.recupererVehicules();
    }

    @GetMapping("/getVehiculeById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return iVehicule.recupererVehiculeByid(id);
    }

    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehicule.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehicule.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/marque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable String marque) {
        return iVehicule.recupererVehiculesParMarque(marque);
    }

    @GetMapping("/marque/{marque}/modele/{modele}")
    public List<Vehicule> getByMarqueEtModele(@PathVariable String marque, @PathVariable String modele) {
        return iVehicule.recupererVehiculesParMarqueEtModele(marque, modele);
    }

    @GetMapping("/marque/{marque}/categorie/{categorie}")
    public List<Vehicule> getByMarqueOuCategorie(@PathVariable String marque, @PathVariable CategorieVehicule categorie) {
        return iVehicule.recupererVehiculesParMarqueOuCategorie(marque, categorie);
    }

    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> getByTarifInferieur(@PathVariable BigDecimal tarif) {
        return iVehicule.recupererVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/statut/{statut}")
    public List<Vehicule> getByStatutTriesParTarif(@PathVariable StatutVehicule statut) {
        return iVehicule.recupererVehiculesParStatutTriesParTarif(statut);
    }

    @GetMapping("/villeAgence/{ville}")
    public List<Vehicule> getByVilleAgence(@PathVariable String ville) {
        return iVehicule.recupererVehiculesParVilleAgence(ville);
    }

    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return iVehicule.getVehiculesByAgence(idAgence);
    }
}