package com.techsolutions.tienda;

import java.util.List;

public class ConsolaTienda {

    private final CatalogoProductos catalogo;

    public ConsolaTienda(CatalogoProductos catalogo) {
        this.catalogo = catalogo;
    }

    public String ejecutar(String linea) {
        try {
            String[] x = linea.split(" ");
            if (x[0].equals("buscar")) {
                Producto p = catalogo.buscarPorCodigo(x[1]).get();
                return p.nombre() + " - $" + p.precio();
            } else if (x[0].equals("total")) {
                ItemPedido i = new ItemPedido(catalogo.buscarPorCodigo(x[1]).get(),
                        Integer.parseInt(x[2]));
                return "Total a pagar: $" + new CalculadoraPedido()
                        .calcularTotal(List.of(i), x.length > 3 ? x[3] : null);
            }
            return "Error 1";
        } catch (NumberFormatException e) {
            return e.toString();
        }
    }
}
