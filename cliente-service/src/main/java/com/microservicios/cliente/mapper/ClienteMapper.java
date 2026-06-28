package com.microservicios.cliente.mapper;

import com.microservicios.cliente.dto.ClienteRequestDTO;
import com.microservicios.cliente.dto.ClienteResponseDTO;
import com.microservicios.cliente.entity.Cliente;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    Cliente toEntity(ClienteRequestDTO dto);

    ClienteResponseDTO toResponseDTO(Cliente cliente);

    @Mapping(target = "idCliente", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    void updateEntityFromDTO(ClienteRequestDTO dto,
                             @MappingTarget Cliente cliente);
}