
package com.microservicios.pedido.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResponseDTO {
    private Integer idCliente;
    private String  nombres;
    private String  apellidos;
    private String  dni;
    private String  correo;
    private String  telefono;
    private String  estado;
}