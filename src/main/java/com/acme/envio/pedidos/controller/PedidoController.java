package com.acme.envio.pedidos.controller;

import com.acme.envio.pedidos.dto.json.EnviarPedidoRequest;
import com.acme.envio.pedidos.dto.json.EnviarPedidoResponse;
import com.acme.envio.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Slf4j
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping("/enviar")
    public ResponseEntity<EnviarPedidoResponse> enviarPedido(@RequestBody EnviarPedidoRequest request) {
        log.info("Recibida petición para enviar pedido");
        EnviarPedidoResponse response = pedidoService.enviarPedido(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service is running");
    }
}