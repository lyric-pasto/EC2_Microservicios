package com.microservicios.pedido.service;

import com.microservicios.pedido.dto.PedidoRequestDTO;
import com.microservicios.pedido.dto.PedidoResponseDTO;
import java.util.List;

public interface PedidoService {
    List<PedidoResponseDTO> listarTodos();
    PedidoResponseDTO       obtenerPorId(Integer id);
    List<PedidoResponseDTO> obtenerPorClienteId(Integer clienteId);
    PedidoResponseDTO       crear(PedidoRequestDTO dto);
    PedidoResponseDTO       actualizar(Integer id, PedidoRequestDTO dto);
    void                    eliminar(Integer id);
}