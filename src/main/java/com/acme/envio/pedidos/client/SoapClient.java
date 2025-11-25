package com.acme.envio.pedidos.client;

import com.acme.envio.pedidos.dto.xml.*;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SoapClient {

    private final XmlMapper xmlMapper = new XmlMapper();

    @Value("${soap.endpoint.url:https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84}")
    private String soapEndpoint;

    @Value("${soap.mock.enabled:true}")
    private boolean mockEnabled;

    public Envelope sendSoapRequest(Envelope request) {
        try {
            String xmlRequest = xmlMapper.writeValueAsString(request);
            log.info("Sending SOAP Request: {}", xmlRequest);
            if (mockEnabled) {
                log.info("Mock mode enabled - Simulating SOAP response");
                return createMockResponse();
            }
            log.warn("Mock disabled but external service call not implemented");
            return createMockResponse();

        } catch (Exception e) {
            log.error("Error calling SOAP service", e);
            throw new RuntimeException("Error en la comunicación con el servicio SOAP", e);
        }
    }

    private Envelope createMockResponse() {
        EnvioPedidoResponse response = new EnvioPedidoResponse();
        response.setCodigo("80375472");
        response.setMensaje("Entregado exitosamente al cliente");

        EnvioPedidoAcmeResponse acmeResponse = new EnvioPedidoAcmeResponse();
        acmeResponse.setEnvioPedidoResponse(response);

        Body body = new Body();
        body.setEnvioPedidoAcmeResponse(acmeResponse);

        Envelope envelope = new Envelope();
        envelope.setBody(body);

        try {
            String xmlResponse = xmlMapper.writeValueAsString(envelope);
            log.info("Mock SOAP Response: {}", xmlResponse);
        } catch (Exception e) {
            log.error("Error serializing mock response", e);
        }

        return envelope;
    }
}