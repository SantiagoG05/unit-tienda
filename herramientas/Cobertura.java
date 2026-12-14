import java.io.File;
import org.jacoco.core.analysis.Analyzer;
import org.jacoco.core.analysis.CoverageBuilder;
import org.jacoco.core.analysis.IClassCoverage;
import org.jacoco.core.analysis.ICounter;
import org.jacoco.core.tools.ExecFileLoader;

public class Cobertura {
    public static void main(String[] args) throws java.io.IOException {
        ExecFileLoader loader = new ExecFileLoader();
        loader.load(new File(args[0]));
        CoverageBuilder builder = new CoverageBuilder();
        new Analyzer(loader.getExecutionDataStore(), builder).analyzeAll(new File(args[1]));
        int[] t = new int[4];
        for (IClassCoverage c : builder.getClasses()) {
            sumar(t, 0, c.getLineCounter());
            sumar(t, 2, c.getBranchCounter());
        }
        System.out.printf("lineas=%d/%d (%.1f%%)%nramas=%d/%d (%.1f%%)%n",
                t[0], t[1], 100.0 * t[0] / t[1], t[2], t[3], 100.0 * t[2] / t[3]);
    }

    private static void sumar(int[] t, int i, ICounter c) {
        t[i] += c.getCoveredCount();
        t[i + 1] += c.getTotalCount();
    }
}
