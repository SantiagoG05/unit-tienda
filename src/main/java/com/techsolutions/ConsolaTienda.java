package com.techsolutions;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsolaTienda {

    private static final String AYUDA = """
            Comandos disponibles:
              buscar <código>
              total <código> <cantidad> [cupón]
              ayuda
              salir""";
    private static final int PARTES_BUSCAR = 2;
    private static final int PARTES_TOTAL = 3;

    private final CatalogoProductos catalogo;
    private final CalculadoraPedido calculadora = new CalculadoraPedido();

    public ConsolaTienda(CatalogoProductos catalogo) {
        this.catalogo = catalogo;
    }

    public String ejecutar(String linea) {
        String[] partes = linea == null ? new String[] {""} : linea.trim().split("\\s+");
        try {
            return switch (partes[0].toLowerCase()) {
                case "buscar" -> buscar(partes);
                case "total" -> total(partes);
                case "ayuda" -> AYUDA;
                default -> "No reconozco ese comando.\n" + AYUDA;
            };
        } catch (NumberFormatException e) {
            return "La cantidad debe ser un número entero, por ejemplo: total P1 2";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    private String buscar(String[] partes) {
        exigir(partes, PARTES_BUSCAR, "buscar <código>");
        Producto producto = obtener(partes[1]);
        return producto.nombre() + " - $" + producto.precio();
    }

    private String total(String[] partes) {
        exigir(partes, PARTES_TOTAL, "total <código> <cantidad> [cupón]");
        ItemPedido item = new ItemPedido(obtener(partes[1]), Integer.parseInt(partes[2]));
        String cupon = partes.length > PARTES_TOTAL ? partes[PARTES_TOTAL] : null;
        BigDecimal valor = calculadora.calcularTotal(List.of(item), cupon);
        return "Total a pagar: $" + valor;
    }

    private void exigir(String[] partes, int minimo, String uso) {
        if (partes.length < minimo) {
            throw new IllegalArgumentException("Faltan datos. Uso: " + uso);
        }
    }

    private Producto obtener(String codigo) {
        return catalogo.buscarPorCodigo(codigo).orElseThrow(() -> new IllegalArgumentException(
                "No existe un producto con el código " + codigo + "."));
    }

    public static void main(String[] args) {
        CatalogoProductos catalogo = new CatalogoProductos();
        catalogo.agregar(new Producto("P1", "Teclado", new BigDecimal("50000")));
        ConsolaTienda consola = new ConsolaTienda(catalogo);
        System.out.println(AYUDA);
        try (Scanner entrada = new Scanner(System.in)) {
            while (entrada.hasNextLine()) {
                String linea = entrada.nextLine();
                if ("salir".equalsIgnoreCase(linea.trim())) {
                    return;
                }
                System.out.println(consola.ejecutar(linea));
            }
        }
    }
}
