package com.example.identification.controller.mapper;

import com.example.identification.controller.dto.ClientDTO;
import com.example.identification.model.ClientModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientModel toModel(ClientDTO clientDTO);

    ClientDTO toDto(ClientModel clientModel);
}
