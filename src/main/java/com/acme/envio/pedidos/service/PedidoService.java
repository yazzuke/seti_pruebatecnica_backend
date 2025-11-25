package com.acme.envio.pedidos.service;

import com.acme.envio.pedidos.dto.json.EnviarPedidoRequest;
import com.acme.envio.pedidos.dto.json.EnviarPedidoResponse;

public interface PedidoService {
    EnviarPedidoResponse enviarPedido(EnviarPedidoRequest request);
}