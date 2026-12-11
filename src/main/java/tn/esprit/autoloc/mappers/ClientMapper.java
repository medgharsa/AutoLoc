package tn.esprit.autoloc.mappers;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.entities.Client;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    // DTO (requête) -> Entité ; date du jour si dateInscription n'est pas fournie
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "dateInscription",
             expression = "java(dto.getDateInscription() != null ? dto.getDateInscription() : java.time.LocalDate.now())")
    Client toEntity(ClientRequestDto dto);

    // Entité -> DTO (réponse)
    ClientResponseDto toDto(Client client);

    List<ClientResponseDto> toDtoList(List<Client> clients);

    // Mise à jour d'une entité existante (les champs null du DTO sont ignorés)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientRequestDto dto, @MappingTarget Client client);
}
