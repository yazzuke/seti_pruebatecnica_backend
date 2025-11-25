package com.acme.envio.pedidos.dto.json;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnviarPedidoResponse {
    private PedidoResponseJson enviarPedidoRespuesta;
}