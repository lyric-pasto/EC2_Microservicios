
package com.microservicios.pedido.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoResponseDTO {
    private Integer    idPedido;
    private String     codigoPedido;
    private Integer    clienteId;
   
    private String     clienteNombres;
    private String     clienteApellidos;

    private String     producto;
    private String     descripcion;
    private Integer    cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;
    private LocalDate  fechaPedido;
    private String     estado;
}