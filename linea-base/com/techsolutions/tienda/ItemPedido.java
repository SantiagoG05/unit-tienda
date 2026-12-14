package com.techsolutions.tienda;

import java.math.BigDecimal;

public record ItemPedido(Producto producto, int cantidad) {

    public BigDecimal subtotal() {
        return producto.precio().multiply(BigDecimal.valueOf(cantidad));
    }
}
