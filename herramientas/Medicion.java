import com.techsolutions.tienda.*;
import java.math.BigDecimal;
import java.util.Arrays;

public class Medicion {
    public static void main(String[] args) {
        CatalogoProductos catalogo = new CatalogoProductos();
        for (int i = 0; i < 100_000; i++) {
            catalogo.agregar(new Producto("P" + i, "Producto", BigDecimal.ONE));
        }
        ServicioAutenticacion auth = new ServicioAutenticacion(new CredencialesEnMemoria());
        auth.registrar("ana", "Clave-Segura-2026".toCharArray());
        double[] busqueda = new double[7];
        double[] login = new double[7];
        for (int r = -2; r < 7; r++) { // 2 rondas de calentamiento
            long t0 = System.nanoTime();
            int hallados = 0;
            for (int i = 0; i < 10_000; i++) {
                hallados += catalogo.buscarPorCodigo("P" + (99_999 - i)).isPresent() ? 1 : 0;
            }
            long t1 = System.nanoTime();
            auth.autenticar("ana", "Clave-Segura-2026".toCharArray());
            long t2 = System.nanoTime();
            if (hallados != 10_000) {
                throw new IllegalStateException("Resultado inválido");
            }
            if (r >= 0) {
                busqueda[r] = (t1 - t0) / 1e6;
                login[r] = (t2 - t1) / 1e6;
            }
        }
        Arrays.sort(busqueda);
        Arrays.sort(login);
        System.out.printf("busqueda_ms=%.2f%nlogin_ms=%.2f%n", busqueda[3], login[3]);
    }
}
