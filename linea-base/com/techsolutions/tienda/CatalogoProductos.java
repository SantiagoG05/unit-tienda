package com.techsolutions.tienda;

import java.util.*;

public class CatalogoProductos {

    public List<Producto> l = new ArrayList<>();

    public void agregar(Producto producto) {
        l.add(producto);
    }

    public Optional<Producto> buscarPorCodigo(String codigo) {
        for (Producto p : l) {
            if (p.codigo().equals(codigo)) return Optional.of(p);
        }
        return Optional.empty();
    }
}
