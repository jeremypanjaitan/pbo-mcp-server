package id.ac.unai.pbo.mcp.operation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class OperationTest {

    @Test
    void addOperationMenjumlahkan() {
        assertEquals(5.0, new AddOperation().apply(2, 3));
    }

    @Test
    void multiplyOperationMengalikan() {
        assertEquals(2500.0, new MultiplyOperation().apply(100, 25));
    }

    /** Tambahkan operasi baru ke sini, otomatis ikut diuji kontraknya. */
    static Stream<Operation> semuaOperasi() {
        return Stream.of(new AddOperation(), new MultiplyOperation());
    }

    /**
     * Liskov Substitution: setiap Operation harus memenuhi kontrak yang sama
     * (murni, deterministik), sehingga bisa dipakai di mana pun Operation diminta.
     */
    @ParameterizedTest
    @MethodSource("semuaOperasi")
    void setiapOperasiMemenuhiKontrak(Operation operasi) {
        double[][] masukan = {{0, 0}, {2, 3}, {-1.5, 4}, {1e10, 1e-10}};
        for (double[] pasangan : masukan) {
            double pertama = operasi.apply(pasangan[0], pasangan[1]);
            double kedua = operasi.apply(pasangan[0], pasangan[1]);
            assertEquals(pertama, kedua, "input sama harus menghasilkan hasil sama");
            assertTrue(Double.isFinite(pertama), "input terbatas harus menghasilkan angka terbatas");
        }
    }
}
