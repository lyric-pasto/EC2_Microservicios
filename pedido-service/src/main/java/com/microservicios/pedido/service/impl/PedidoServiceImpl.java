package com.microservicios.pedido.service.impl;

import com.microservicios.pedido.client.ClienteClient;
import com.microservicios.pedido.dto.*;
import com.microservicios.pedido.entity.Pedido;
import com.microservicios.pedido.mapper.PedidoMapper;
import com.microservicios.pedido.repository.PedidoRepository;
import com.microservicios.pedido.service.PedidoService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper     pedidoMapper;
    private final ClienteClient    clienteClient;

    @Override
    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::mapConCliente)
                .toList();
    }

    @Override
    public PedidoResponseDTO obtenerPorId(@NonNull Integer id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Pedido no encontrado con id: " + id));
        return mapConCliente(pedido);
    }

    @Override
    public List<PedidoResponseDTO> obtenerPorClienteId(Integer clienteId) {
        return pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::mapConCliente)
                .toList();
    }

    @Override
    public PedidoResponseDTO crear(PedidoRequestDTO dto) {
        // ✅ Comunicación con cliente-service — valida que el cliente exista
        ClienteResponseDTO cliente = clienteClient
                .obtenerClientePorId(dto.getClienteId());
        if (cliente == null) {
            throw new RuntimeException(
                    "Cliente no encontrado con id: " + dto.getClienteId());
        }

        Pedido pedido = pedidoMapper.toEntity(dto);

        // Calcular subtotal, IGV y total automáticamente
        calcularTotales(pedido);

        pedido.setFechaPedido(LocalDate.now());
        pedido.setCodigoPedido(generarCodigo());
        if (pedido.getEstado() == null || pedido.getEstado().isBlank()) {
            pedido.setEstado("PENDIENTE");
        }

        Pedido guardado = pedidoRepository.save(pedido);
        PedidoResponseDTO response = pedidoMapper.toResponseDTO(guardado);

        // Agrega datos del cliente en la respuesta
        response.setClienteNombres(cliente.getNombres());
        response.setClienteApellidos(cliente.getApellidos());

        return response;
    }

    @Override
    public PedidoResponseDTO actualizar(@NonNull Integer id,
                                         PedidoRequestDTO dto) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Pedido no encontrado con id: " + id));
        pedidoMapper.updateEntityFromDTO(dto, pedido);
        calcularTotales(pedido);
        Pedido actualizado = pedidoRepository.save(
                Objects.requireNonNull(pedido));
        return mapConCliente(actualizado);
    }

    @Override
    public void eliminar(@NonNull Integer id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException(
                    "Pedido no encontrado con id: " + id);
        }
        pedidoRepository.deleteById(id);
    }

    // ── Métodos privados de apoyo ─────────────────────────

    private void calcularTotales(Pedido pedido) {
        BigDecimal cantidad  = BigDecimal.valueOf(pedido.getCantidad());
        BigDecimal subtotal  = pedido.getPrecioUnitario().multiply(cantidad);
        BigDecimal igv       = subtotal.multiply(new BigDecimal("0.18"))
                                       .setScale(2, RoundingMode.HALF_UP);
        BigDecimal total     = subtotal.add(igv);
        pedido.setSubtotal(subtotal.setScale(2, RoundingMode.HALF_UP));
        pedido.setIgv(igv);
        pedido.setTotal(total.setScale(2, RoundingMode.HALF_UP));
    }

    private String generarCodigo() {
        String fecha  = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long   count  = pedidoRepository.count() + 1;
        return String.format("PED-%s-%03d", fecha, count);
    }

    private PedidoResponseDTO mapConCliente(Pedido pedido) {
        PedidoResponseDTO response = pedidoMapper.toResponseDTO(pedido);
        try {
            ClienteResponseDTO cliente = clienteClient
                    .obtenerClientePorId(pedido.getClienteId());
            if (cliente != null) {
                response.setClienteNombres(cliente.getNombres());
                response.setClienteApellidos(cliente.getApellidos());
            }
        } catch (Exception e) {
            // Si cliente-service no responde, el pedido igual se retorna
            response.setClienteNombres("No disponible");
            response.setClienteApellidos("");
        }
        return response;
    }
}