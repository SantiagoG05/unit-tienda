package com.techsolutions;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CredencialesEnMemoria implements RepositorioCredenciales {

    private final Map<String, String> datos = new ConcurrentHashMap<>();

    @Override
    public void guardar(String usuario, String claveProtegida) {
        datos.put(usuario, claveProtegida);
    }

    @Override
    public Optional<String> buscar(String usuario) {
        return Optional.ofNullable(datos.get(usuario));
    }
}