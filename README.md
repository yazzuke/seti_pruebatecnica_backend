##  Instalación y Ejecución
```bash

docker-compose up --build

docker-compose logs -f

docker-compose down
```


## Endpoints

### 1 Enviar Pedido
Transforma JSON a XML, simula llamada SOAP y retorna respuesta en JSON.

**Endpoint:** `POST /api/pedidos/enviar`

**Request:**
```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

**Response:**
```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

### 2. Health Check
Verifica el estado del servicio.

**Endpoint:** `GET /api/pedidos/health`

**Response:** `Service is running`



