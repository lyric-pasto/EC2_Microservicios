package com.microservicios.cliente.service.impl;

import com.microservicios.cliente.dto.ClienteRequestDTO;
import com.microservicios.cliente.dto.ClienteResponseDTO;
import com.microservicios.cliente.entity.Cliente;
import com.microservicios.cliente.mapper.ClienteMapper;
import com.microservicios.cliente.repository.ClienteRepository;
import com.microservicios.cliente.service.ClienteService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(clienteMapper::toResponseDTO)
                .toList();
    }

    @Override
    public ClienteResponseDTO obtenerPorId(@NonNull Integer id) {   // ✅ línea 31
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Cliente no encontrado con id: " + id));
        return clienteMapper.toResponseDTO(cliente);
    }

    @Override
    public ClienteResponseDTO obtenerPorDni(String dni) {
        Cliente cliente = clienteRepository.findByDni(
                Objects.requireNonNull(dni, "El DNI no puede ser null"))
                .orElseThrow(() -> new RuntimeException(
                        "Cliente no encontrado con DNI: " + dni));
        return clienteMapper.toResponseDTO(cliente);
    }

    @Override
    public ClienteResponseDTO crear(ClienteRequestDTO dto) {
        Cliente cliente = clienteMapper.toEntity(dto);
        cliente.setFechaRegistro(LocalDate.now());
        if (cliente.getEstado() == null || cliente.getEstado().isBlank()) {
            cliente.setEstado("ACTIVO");
        }
        Cliente guardado = clienteRepository.save(cliente);
        return clienteMapper.toResponseDTO(guardado);
    }

    @Override
    public ClienteResponseDTO actualizar(@NonNull Integer id,   // ✅ línea 57
                                          ClienteRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Cliente no encontrado con id: " + id));
        clienteMapper.updateEntityFromDTO(dto, cliente);
        Cliente actualizado = clienteRepository.save(
        Objects.requireNonNull(cliente, "El cliente no puede ser null"));  // ✅ línea 61
        return clienteMapper.toResponseDTO(actualizado);
    }

    @Override       
    public void eliminar(@NonNull Integer id) {              // ✅ líneas 66 y 69
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException(
                    "Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }
}