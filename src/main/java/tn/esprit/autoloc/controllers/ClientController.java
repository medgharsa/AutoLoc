package tn.esprit.autoloc.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.services.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("client")
public class ClientController {
    private final IClientService clientService;

    @PostMapping
    public ClientResponseDto ajouterClient(@Valid @RequestBody ClientRequestDto dto){
        return clientService.ajouterClient(dto);
    }

    @PutMapping("/update/{idClient}")
    public ClientResponseDto modifierClient(@PathVariable Long idClient, @Valid @RequestBody ClientRequestDto dto){
        return clientService.modifierClient(idClient, dto);
    }

    @GetMapping
    public List<ClientResponseDto> getAll(){
        return clientService.consulterClients();
    }

    @GetMapping("/getById/{idClient}")
    public ClientResponseDto getClientById(@PathVariable Long idClient){
        return clientService.consulterClientById(idClient);
    }

    @DeleteMapping("/delete/{idClient}")
    public void deleteById(@PathVariable Long idClient){
        clientService.supprimerClientById(idClient);
    }

    @GetMapping("/countReservations")
    public List<Object[]> countReservationsByClient(){
        return clientService.countReservationsByClient();
    }
}
