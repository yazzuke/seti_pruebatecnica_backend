package com.acme.envio.pedidos.dto.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnvioPedidoAcmeResponse {
    @JacksonXmlProperty(localName = "EnvioPedidoResponse")
    private EnvioPedidoResponse envioPedidoResponse;
}