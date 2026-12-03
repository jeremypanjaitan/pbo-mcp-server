package id.ac.unai.pbo.mcp.operation;

import org.springframework.stereotype.Component;

/** Penjumlahan. Satu-satunya alasan class ini berubah: aturan penjumlahan berubah. */
@Component
public class AddOperation implements Operation {

    @Override
    public double apply(double a, double b) {
        return a + b;
    }
}
