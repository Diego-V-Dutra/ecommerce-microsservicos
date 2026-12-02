package com.diego.ecommerce.order.messaging;

import java.math.BigDecimal;

public record PedidoCriadoEvent(
    Long pedidoId,
    BigDecimal total
){
}
