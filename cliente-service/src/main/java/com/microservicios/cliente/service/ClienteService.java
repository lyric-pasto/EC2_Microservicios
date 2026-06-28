package com.microservicios.cliente.service;
import lombok.NonNull;
import com.microservicios.cliente.dto.ClienteRequestDTO;
import com.microservicios.cliente.dto.ClienteResponseDTO;
import java.util.List;

public interface ClienteService {
    List<ClienteResponseDTO> listarTodos();
    ClienteResponseDTO obtenerPorId(@NonNull Integer id);
    ClienteResponseDTO obtenerPorDni(String dni);
    ClienteResponseDTO crear(ClienteRequestDTO dto);
    ClienteResponseDTO actualizar(@NonNull Integer id, ClienteRequestDTO dto);
    void eliminar(@NonNull Integer id);
}


