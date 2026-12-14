import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.techsolutions.CalculadoraPedido;
import com.techsolutions.CatalogoProductos;
import com.techsolutions.ItemPedido;
import com.techsolutions.Producto;

@Tag("funcionalidad")
class FuncionalidadTest {

    private final CalculadoraPedido calculadora = new CalculadoraPedido();

    private static Producto producto(String precio) {
        return new Producto("P1", "Teclado", new BigDecimal(precio));
    }

    @Test
    @DisplayName("RF1 Rechaza productos con precio no positivo")
    void rechazaPrecioInvalido() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, () -> producto("0"));
        assertEquals("El precio debe ser mayor que cero", exception.getMessage());
    }

    @Test
    @DisplayName("RF2 Rechaza códigos duplicados")
    void rechazaDuplicados() {
        CatalogoProductos catalogo = new CatalogoProductos();
        catalogo.agregar(producto("10"));
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> catalogo.agregar(producto("20")));
        assertTrue(exception.getMessage().contains("duplicado")
                || exception.getMessage().contains("duplicada")
                || exception.getMessage().contains("existe"));
    }

    @Test
    @DisplayName("RF3 Encuentra un producto por su código")
    void buscaPorCodigo() {
        CatalogoProductos catalogo = new CatalogoProductos();
        catalogo.agregar(producto("10"));
        assertTrue(catalogo.buscarPorCodigo("P1").isPresent());
    }

    @ParameterizedTest(name = "cantidad={0}")
    @CsvSource({"0", "-1"})
    @DisplayName("RF4 Rechaza cantidades no positivas")
    void rechazaCantidad(int cantidad) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(producto("10"), cantidad));
        assertTrue(exception.getMessage().contains("cantidad")
                || exception.getMessage().contains("Cantidad"));
    }

    @ParameterizedTest(name = "precio={0}, cupón={1}, total={2}")
    @CsvSource({
        "50000, , 67500.00",
        "50000, AHORRO10, 61550.00",
        "99999, , 126998.81",
        "100000, , 119000.00"
    })
    @DisplayName("RF5-RF7 Cupón, IVA y envío gratis desde 100000")
    void calculaTotal(String precio, String cupon, String esperado) {
        BigDecimal total = calculadora.calcularTotal(
                List.of(new ItemPedido(producto(precio), 1)), cupon);
        assertEquals(new BigDecimal(esperado), total);
    }
}