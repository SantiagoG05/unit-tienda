package com.techsolutions;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CatalogoProductos {

    private final Map<String, Producto> productos = new HashMap<>();

    public void agregar(Producto producto) {
        if (productos.putIfAbsent(producto.codigo(), producto) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un producto con el código " + producto.codigo() + ".");
        }
    }

    public Optional<Producto> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(productos.get(codigo));
    }
}