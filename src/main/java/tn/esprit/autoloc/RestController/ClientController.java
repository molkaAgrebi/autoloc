package tn.esprit.autoloc.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Services.IClient;

import java.util.List;

@RestController
@RequestMapping("/api/client")
@RequiredArgsConstructor
public class ClientController {

    private final IClient iClient;

    @PostMapping
    public ClientResponseDto addClient(@Valid @RequestBody ClientRequestDto dto) {
        return iClient.ajouterClientDto(dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto getClientById(@PathVariable Long id) {
        return iClient.recupererClientDtoByid(id);
    }

    @PutMapping("/updateClient")
    public Client updateClient(@RequestBody Client client) {
        return iClient.modifierClient(client);
    }

    @DeleteMapping("/deleteClient/{id}")
    public void deleteClient(@PathVariable Long id) {
        iClient.supprimerClient(id);
    }

    @GetMapping("/getAllClients")
    public List<Client> getAllClients() {
        return iClient.recupererClients();
    }

    @GetMapping("/nomContient/{nom}")
    public List<Client> getByNomContenant(@PathVariable String nom) {
        return iClient.recupererClientsParNomContenant(nom);
    }

    @GetMapping("/countReservations")
    public List<Object[]> countReservationsByClient() {
        return iClient.countReservationsByClient();
    }
}