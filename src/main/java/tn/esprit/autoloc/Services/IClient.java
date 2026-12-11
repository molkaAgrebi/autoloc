package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;
import java.util.Set;

public interface IClient {

    Client ajouterClient(Client cl);
    void supprimerClient(long idClient);
    List<Client> recupererClients();
    Set<Client> findClients();
    Client recupererClientByid(long idClient);
    Client modifierClient(Client cl);

    ClientResponseDto ajouterClientDto(ClientRequestDto dto);
    ClientResponseDto recupererClientDtoByid(long idClient);

    List<Client> recupererClientsParNomContenant(String nom);

    List<Object[]> countReservationsByClient();
}
