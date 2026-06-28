package com.microservicios.pedido.client;

import com.microservicios.pedido.dto.ClienteResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ClienteClient {

    private final RestTemplate restTemplate;

    @Value("${cliente.service.url}")
    private String clienteServiceUrl;

    public ClienteResponseDTO obtenerClientePorId(Integer clienteId) {
        String url = clienteServiceUrl + "/api/clientes/" + clienteId;
        return restTemplate.getForObject(url, ClienteResponseDTO.class);
    }
}