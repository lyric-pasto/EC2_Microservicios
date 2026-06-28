package com.microservicios.pedido.mapper;

import com.microservicios.pedido.dto.PedidoRequestDTO;
import com.microservicios.pedido.dto.PedidoResponseDTO;
import com.microservicios.pedido.entity.Pedido;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    @Mapping(target = "idPedido",      ignore = true)
    @Mapping(target = "codigoPedido",  ignore = true)
    @Mapping(target = "subtotal",      ignore = true)
    @Mapping(target = "igv",           ignore = true)
    @Mapping(target = "total",         ignore = true)
    @Mapping(target = "fechaPedido",   ignore = true)
    Pedido toEntity(PedidoRequestDTO dto);

    @Mapping(target = "clienteNombres",   ignore = true)
    @Mapping(target = "clienteApellidos", ignore = true)
    PedidoResponseDTO toResponseDTO(Pedido pedido);

    @Mapping(target = "idPedido",      ignore = true)
    @Mapping(target = "codigoPedido",  ignore = true)
    @Mapping(target = "subtotal",      ignore = true)
    @Mapping(target = "igv",           ignore = true)
    @Mapping(target = "total",         ignore = true)
    @Mapping(target = "fechaPedido",   ignore = true)
    void updateEntityFromDTO(PedidoRequestDTO dto,
                             @MappingTarget Pedido pedido);
}