import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.techsolutions.CredencialesEnMemoria;
import com.techsolutions.ServicioAutenticacion;

@Tag("seguridad")
class SeguridadTest {

    private final CredencialesEnMemoria repositorio = new CredencialesEnMemoria();
    private final ServicioAutenticacion servicio = new ServicioAutenticacion(repositorio);

    private static char[] clave() {
        return "Clave-Segura-2026".toCharArray();
    }

    @Test
    @DisplayName("RF8 Autentica credenciales válidas")
    void autenticaValido() {
        servicio.registrar("ana", clave());
        assertTrue(servicio.autenticar("ana", clave()));
        assertFalse(servicio.autenticar("ana", "otra-clave-000".toCharArray()));
    }

    @Test
    @DisplayName("RF9 Exige contraseña de mínimo 10 caracteres")
    void exigeLongitud() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> servicio.registrar("ana", "123".toCharArray()));
        assertTrue(exception.getMessage().contains("contraseña"));
    }

    @Test
    @DisplayName("RF10 Bloquea la cuenta tras 3 intentos fallidos")
    void bloqueaCuenta() {
        servicio.registrar("ana", clave());
        for (int i = 0; i < 3; i++) {
            servicio.autenticar("ana", "clave-errada".toCharArray());
        }
        assertFalse(servicio.autenticar("ana", clave()));
    }

    @Test
    @DisplayName("RNF1 Dos claves iguales no producen el mismo valor almacenado")
    void usaSal() {
        servicio.registrar("ana", clave());
        servicio.registrar("luis", clave());
        assertNotEquals(repositorio.buscar("ana"), repositorio.buscar("luis"));
    }
}
