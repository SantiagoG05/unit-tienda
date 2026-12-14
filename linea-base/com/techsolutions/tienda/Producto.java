package com.techsolutions.tienda;

import java.math.BigDecimal;

public record Producto(String codigo, String nombre, BigDecimal precio) {

    public Producto {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del producto es obligatorio.");
        }
        if (precio == null || precio.signum() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
    }
}
