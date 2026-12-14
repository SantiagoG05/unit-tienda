package com.techsolutions;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class CalculadoraPedido {

    private static final String CUPON = "AHORRO10";
    private static final BigDecimal DESCUENTO = new BigDecimal("0.10");
    private static final BigDecimal IVA = new BigDecimal("0.19");
    private static final BigDecimal MINIMO_ENVIO_GRATIS = new BigDecimal("100000");
    private static final BigDecimal COSTO_ENVIO = new BigDecimal("8000");

    public BigDecimal calcularTotal(List<ItemPedido> items, String cupon) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("El pedido no tiene productos.");
        }
        BigDecimal base = aplicarCupon(subtotal(items), cupon);
        BigDecimal total = base.add(base.multiply(IVA)).add(envio(base));
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal subtotal(List<ItemPedido> items) {
        return items.stream()
                .map(ItemPedido::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal aplicarCupon(BigDecimal valor, String cupon) {
        return CUPON.equals(cupon)
                ? valor.subtract(valor.multiply(DESCUENTO))
                : valor;
    }

    private BigDecimal envio(BigDecimal base) {
        return base.compareTo(MINIMO_ENVIO_GRATIS) >= 0 ? BigDecimal.ZERO : COSTO_ENVIO;
    }
}