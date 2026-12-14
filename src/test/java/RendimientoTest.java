import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.techsolutions.CatalogoProductos;
import com.techsolutions.Producto;

@Tag("rendimiento")
class RendimientoTest {

    private static final int PRODUCTOS = 100_000;
    private static final int BUSQUEDAS = 10_000;

    @Test
    @DisplayName("RNF2 10.000 búsquedas en 100.000 productos en menos de 1 s")
    void busquedaEscala() {
        CatalogoProductos catalogo = new CatalogoProductos();
        for (int i = 0; i < PRODUCTOS; i++) {
            catalogo.agregar(new Producto("P" + i, "Producto " + i, BigDecimal.ONE));
        }
        assertTimeout(Duration.ofSeconds(1), () -> {
            for (int i = 0; i < BUSQUEDAS; i++) {
                String codigo = "P" + (PRODUCTOS - 1 - i);
                assertTrue(catalogo.buscarPorCodigo(codigo).isPresent());
            }
        });
    }
}
