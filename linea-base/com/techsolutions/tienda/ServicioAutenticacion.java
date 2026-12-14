package com.techsolutions.tienda;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class ServicioAutenticacion {

    private final RepositorioCredenciales repositorio;

    public ServicioAutenticacion(RepositorioCredenciales repositorio) {
        this.repositorio = repositorio;
    }

    public void registrar(String usuario, char[] clave) {
        repositorio.guardar(usuario, hash(clave));
    }

    public boolean autenticar(String usuario, char[] clave) {
        return repositorio.buscar(usuario).map(h -> h.equals(hash(clave))).orElse(false);
    }

    public boolean estaBloqueado(String usuario) {
        return false;
    }

    private String hash(char[] clave) {
        try {
            byte[] b = MessageDigest.getInstance("SHA-256")
                    .digest(new String(clave).getBytes());
            return Base64.getEncoder().encodeToString(b);
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }
}
