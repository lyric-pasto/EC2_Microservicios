package com.microservicios.pedido.repository;

import com.microservicios.pedido.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    List<Pedido> findByClienteId(Integer clienteId);

    java.util.Optional<Pedido> findByCodigoPedido(String codigoPedido);
}