package id.ac.unai.pbo.mcp.operation;

import org.springframework.stereotype.Component;

/** Perkalian. Satu-satunya alasan class ini berubah: aturan perkalian berubah. */
@Component
public class MultiplyOperation implements Operation {

    @Override
    public double apply(double a, double b) {
        return a * b;
    }
}
