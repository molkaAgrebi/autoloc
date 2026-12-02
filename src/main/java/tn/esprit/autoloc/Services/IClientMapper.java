package tn.esprit.autoloc.Services;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface IClientMapper {

    Client toEntity(ClientRequestDto dto);

    @Mapping(source = "idClient", target = "id")
    ClientResponseDto toDto(Client client);
}
