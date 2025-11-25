package com.acme.envio.pedidos.dto.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnvioPedidoResponse {
    @JacksonXmlProperty(localName = "Codigo")
    private String codigo;
    
    @JacksonXmlProperty(localName = "Mensaje")
    private String mensaje;
}