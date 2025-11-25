package com.acme.envio.pedidos.mapper;

import com.acme.envio.pedidos.dto.json.EnviarPedidoRequest;
import com.acme.envio.pedidos.dto.json.EnviarPedidoResponse;
import com.acme.envio.pedidos.dto.json.PedidoResponseJson;
import com.acme.envio.pedidos.dto.xml.*;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public Envelope jsonToXml(EnviarPedidoRequest request) {
        EnvioPedidoRequest xmlRequest = new EnvioPedidoRequest();
        xmlRequest.setPedido(request.getEnviarPedido().getNumPedido());
        xmlRequest.setCantidad(request.getEnviarPedido().getCantidadPedido());
        xmlRequest.setEan(request.getEnviarPedido().getCodigoEAN());
        xmlRequest.setProducto(request.getEnviarPedido().getNombreProducto());
        xmlRequest.setCedula(request.getEnviarPedido().getNumDocumento());
        xmlRequest.setDireccion(request.getEnviarPedido().getDireccion());

        EnvioPedidoAcme envioPedidoAcme = new EnvioPedidoAcme();
        envioPedidoAcme.setEnvioPedidoRequest(xmlRequest);

        Body body = new Body();
        body.setEnvioPedidoAcme(envioPedidoAcme);

        Envelope envelope = new Envelope();
        envelope.setBody(body);
        
        return envelope;
    }

    public EnviarPedidoResponse xmlToJson(Envelope envelope) {
        EnvioPedidoResponse xmlResponse = envelope.getBody()
                .getEnvioPedidoAcmeResponse()
                .getEnvioPedidoResponse();

        PedidoResponseJson responseJson = new PedidoResponseJson();
        responseJson.setCodigoEnvio(xmlResponse.getCodigo());
        responseJson.setEstado(xmlResponse.getMensaje());

        EnviarPedidoResponse response = new EnviarPedidoResponse();
        response.setEnviarPedidoRespuesta(responseJson);
        
        return response;
    }
}