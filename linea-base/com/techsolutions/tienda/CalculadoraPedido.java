package com.techsolutions.tienda;

import java.math.*;
import java.util.*;

public class CalculadoraPedido {

    public BigDecimal calcularTotal(List<ItemPedido> items, String cupon) {
        BigDecimal t = BigDecimal.ZERO;
        for (ItemPedido i : items) {
            t = t.add(i.subtotal());
        }
        if (cupon != null) {
            if (cupon.equals("AHORRO10")) {
                if (t.compareTo(BigDecimal.ZERO) > 0) {
                    t = t.multiply(new BigDecimal("0.90"));
                }
            }
        }
        BigDecimal r = t.multiply(new BigDecimal("1.19"));
        if (!(t.compareTo(new BigDecimal(100000)) > 0)) r = r.add(new BigDecimal(8000));
        return r.setScale(2, RoundingMode.HALF_UP);
    }
}
