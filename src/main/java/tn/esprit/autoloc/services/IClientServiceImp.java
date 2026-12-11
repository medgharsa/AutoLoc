package tn.esprit.autoloc.services;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;
import tn.esprit.autoloc.mappers.ClientMapper;
import tn.esprit.autoloc.repositories.ClientRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    ClientRepository clientRepository;
    ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        return clientMapper.toDto(clientRepository.save(client));
    }

    @Override
    public ClientResponseDto modifierClient(Long idClient, ClientRequestDto dto) {
        Client client = trouverClient(idClient);
        clientMapper.updateEntity(dto, client);
        return clientMapper.toDto(clientRepository.save(client));
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClientById(long idClient) {
        return clientMapper.toDto(trouverClient(idClient));
    }

    @Override
    public void supprimerClientById(long idClient) {
        trouverClient(idClient);
        clientRepository.deleteById(idClient);
    }

    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepository.countReservationsByClient();
    }

    private Client trouverClient(long idClient) {
        return clientRepository.findById(idClient)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + idClient));
    }
}
