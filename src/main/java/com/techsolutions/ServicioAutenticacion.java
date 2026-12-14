package com.techsolutions;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class ServicioAutenticacion {

    private static final int LONGITUD_MINIMA = 10;
    private static final int MAXIMO_INTENTOS = 3;

    private final RepositorioCredenciales repositorio;
    private final CifradorClaves cifrador = new CifradorClaves();
    private final Map<String, Integer> fallos = new ConcurrentHashMap<>();

    public ServicioAutenticacion(RepositorioCredenciales repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio, "repositorio");
    }

    public void registrar(String usuario, char[] clave) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario es obligatorio.");
        }
        if (clave == null || clave.length < LONGITUD_MINIMA) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener mínimo " + LONGITUD_MINIMA + " caracteres.");
        }
        if (repositorio.buscar(usuario).isPresent()) {
            throw new IllegalArgumentException("El usuario ya está registrado.");
        }
        repositorio.guardar(usuario, cifrador.proteger(clave));
    }

    public boolean autenticar(String usuario, char[] clave) {
        if (usuario == null || clave == null || estaBloqueado(usuario)) {
            return false;
        }
        boolean valido = repositorio.buscar(usuario)
                .map(almacenada -> cifrador.coincide(clave, almacenada))
                .orElse(false);
        if (valido) {
            fallos.remove(usuario);
        } else {
            fallos.merge(usuario, 1, Integer::sum);
        }
        return valido;
    }

    public boolean estaBloqueado(String usuario) {
        return fallos.getOrDefault(usuario, 0) >= MAXIMO_INTENTOS;
    }
}