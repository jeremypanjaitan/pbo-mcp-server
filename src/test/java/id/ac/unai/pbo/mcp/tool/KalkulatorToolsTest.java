package id.ac.unai.pbo.mcp.tool;

import static org.junit.jupiter.api.Assertions.assertEquals;

import id.ac.unai.pbo.mcp.operation.AddOperation;
import id.ac.unai.pbo.mcp.operation.MultiplyOperation;
import org.junit.jupiter.api.Test;

class KalkulatorToolsTest {

    /**
     * Dependency Inversion: tool hanya bergantung pada interface Operation,
     * jadi cukup diuji dengan operasi palsu (lambda) tanpa Spring.
     */
    @Test
    void toolMendelegasikanKeOperation() {
        KalkulatorTools tools = new KalkulatorTools((a, b) -> 42, (a, b) -> 7);

        assertEquals(42.0, tools.add(1, 2));
        assertEquals(7.0, tools.multiply(1, 2));
    }

    @Test
    void toolDenganOperasiAsli() {
        KalkulatorTools tools = new KalkulatorTools(new AddOperation(), new MultiplyOperation());

        assertEquals(5.0, tools.add(2, 3));
        assertEquals(2500.0, tools.multiply(100, 25));
    }
}
