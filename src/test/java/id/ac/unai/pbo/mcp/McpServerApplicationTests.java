package id.ac.unai.pbo.mcp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import id.ac.unai.pbo.mcp.tool.KalkulatorTools;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class McpServerApplicationTests {

    @Autowired
    private KalkulatorTools tools;

    /**
     * Memastikan wiring @Qualifier benar. Kalau dua Operation tertukar, aplikasi tetap
     * menyala tapi hasilnya salah, dan hanya test ini yang akan menangkapnya.
     */
    @Test
    void springMenyuntikkanOperasiYangBenar() {
        assertEquals(5.0, tools.add(2, 3));
        assertEquals(2500.0, tools.multiply(100, 25));
    }
}
