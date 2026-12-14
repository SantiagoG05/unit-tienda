import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.techsolutions.CatalogoProductos;
import com.techsolutions.ConsolaTienda;
import com.techsolutions.Producto;

@Tag("usabilidad")
class UsabilidadTest {

    private ConsolaTienda consola;

    @BeforeEach
    void preparar() {
        CatalogoProductos catalogo = new CatalogoProductos();
        catalogo.agregar(new Producto("P1", "Teclado", new BigDecimal("50000")));
        consola = new ConsolaTienda(catalogo);
    }

    @Test
    @DisplayName("RNF3 Un comando desconocido muestra la ayuda")
    void muestraAyuda() {
        assertTrue(consola.ejecutar("xyz").contains("Comandos disponibles"));
    }

    @ParameterizedTest(name = "entrada: {0}")
    @ValueSource(strings = {"total P1 dos", "buscar ZZ", "buscar"})
    @DisplayName("RNF4 Los errores se explican sin tecnicismos")
    void erroresComprensibles(String entrada) {
        String respuesta = consola.ejecutar(entrada);
        assertFalse(respuesta.contains("Exception"), respuesta);
    }

    @Test
    @DisplayName("RNF5 Acepta comandos en mayúsculas")
    void toleraMayusculas() {
        assertTrue(consola.ejecutar("BUSCAR P1").contains("Teclado"));
    }
}
