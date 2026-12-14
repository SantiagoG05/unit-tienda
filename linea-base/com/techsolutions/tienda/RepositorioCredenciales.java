package com.techsolutions.tienda;

import java.util.Optional;

public interface RepositorioCredenciales {

    void guardar(String usuario, String claveProtegida);

    Optional<String> buscar(String usuario);
}
