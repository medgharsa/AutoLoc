package tn.esprit.autoloc.services;

import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {

    ClientResponseDto ajouterClient(ClientRequestDto dto);
    ClientResponseDto modifierClient(Long idClient, ClientRequestDto dto);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClientById(long idClient);
    void supprimerClientById(long idClient);

    List<Object[]> countReservationsByClient();
}
