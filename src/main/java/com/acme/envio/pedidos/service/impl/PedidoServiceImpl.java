package com.acme.envio.pedidos.service.impl;


import com.acme.envio.pedidos.client.SoapClient;
import com.acme.envio.pedidos.dto.json.EnviarPedidoRequest;
import com.acme.envio.pedidos.dto.json.EnviarPedidoResponse;
import com.acme.envio.pedidos.dto.xml.Envelope;
import com.acme.envio.pedidos.mapper.PedidoMapper;
import com.acme.envio.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PedidoServiceImpl implements PedidoService {

    private final PedidoMapper pedidoMapper;
    private final SoapClient soapClient;

    @Override
    public EnviarPedidoResponse enviarPedido(EnviarPedidoRequest request) {
        log.info("Procesando pedido: {}", request.getEnviarPedido().getNumPedido());
        
        // Convertir JSON a XML
        Envelope xmlRequest = pedidoMapper.jsonToXml(request);
        
        // Llamar al servicio SOAP
        Envelope xmlResponse = soapClient.sendSoapRequest(xmlRequest);
        
        // Convertir XML a JSON
        EnviarPedidoResponse response = pedidoMapper.xmlToJson(xmlResponse);
        
        log.info("Pedido procesado exitosamente");
        return response;
    }
}