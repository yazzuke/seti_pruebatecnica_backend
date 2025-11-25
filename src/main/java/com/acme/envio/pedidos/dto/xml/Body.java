package com.acme.envio.pedidos.dto.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Body {
    @JacksonXmlProperty(localName = "EnvioPedidoAcme", namespace = "http://WSDLs/EnvioPedidos/EnvioPedidosAcme")
    private EnvioPedidoAcme envioPedidoAcme;
    
    @JacksonXmlProperty(localName = "EnvioPedidoAcmeResponse", namespace = "http://WSDLs/EnvioPedidos/EnvioPedidosAcme")
    private EnvioPedidoAcmeResponse envioPedidoAcmeResponse;
}