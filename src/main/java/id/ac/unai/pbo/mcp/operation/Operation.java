package id.ac.unai.pbo.mcp.operation;

/**
 * Kontrak satu operasi hitung atas dua angka.
 *
 * <p>Interface ini sengaja kecil (satu method) dan tidak tahu apa-apa soal MCP:
 * nama tool dan deskripsinya ada di class tool, bukan di sini (Interface Segregation).
 *
 * <p>Kontrak yang harus dipenuhi SEMUA implementasi, supaya bisa saling menggantikan
 * (Liskov Substitution): operasi bersifat murni, tanpa efek samping, dan input yang sama
 * selalu menghasilkan hasil yang sama.
 */
@FunctionalInterface
public interface Operation {

    double apply(double a, double b);
}
