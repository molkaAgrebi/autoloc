package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Repositories.ClientRepo;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.Services.IClientMapper;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient{

    private final ClientRepo clientRepo;
    private final IClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client cl) {
        return clientRepo.save(cl);
    }

    @Override
    public void supprimerClient(long idClient) {
            clientRepo.deleteById(idClient);
    }

    @Override
    public List<Client> recupererClients() {
        return clientRepo.findAll();
    }

    @Override
    public Set<Client> findClients() {
        return new HashSet<>(clientRepo.findAll());
    }

    @Override
    public Client recupererClientByid(long idClient) {
        return clientRepo.findById(idClient).orElseThrow();
       // return clientRepo.findById(idClient).get();

    }

    @Override
    public Client modifierClient(Client cl) {
        return clientRepo.save(cl);
    }

    @Override
    public ClientResponseDto ajouterClientDto(ClientRequestDto dto) {
        Client cl = clientMapper.toEntity(dto);
        cl.setDateInscription(LocalDate.now());
        Client saved = clientRepo.save(cl);
        return clientMapper.toDto(saved);
    }

    @Override
    public ClientResponseDto recupererClientDtoByid(long idClient) {
        Client cl = clientRepo.findById(idClient).orElseThrow();
        return clientMapper.toDto(cl);
    }

    @Override
    public List<Client> recupererClientsParNomContenant(String nom) {
        return clientRepo.findByNomContaining(nom);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepo.countReservationsByClient();
    }
}
