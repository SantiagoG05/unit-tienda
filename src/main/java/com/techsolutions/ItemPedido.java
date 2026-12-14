package com.techsolutions;

import java.math.BigDecimal;
import java.util.Objects;

public record ItemPedido(Producto producto, int cantidad) {

    public ItemPedido {
        Objects.requireNonNull(producto, "producto");
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
    }

    public BigDecimal subtotal() {
        return producto.precio().multiply(BigDecimal.valueOf(cantidad));
    }
}
