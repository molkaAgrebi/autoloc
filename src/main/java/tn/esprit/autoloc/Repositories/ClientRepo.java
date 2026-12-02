package tn.esprit.autoloc.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.Entities.Client;

import java.util.List;

@Repository
public interface ClientRepo extends JpaRepository<Client,Long> {

    // Containing : WHERE nom LIKE %?%
    List<Client> findByNomContaining(String nom);
}
