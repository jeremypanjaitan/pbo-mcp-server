package id.ac.unai.pbo.mcp.tool;

import id.ac.unai.pbo.mcp.operation.Operation;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * TOOL: fungsi yang boleh dipanggil AI.
 *
 * <p>Class ini hanya "pintu MCP": mendaftarkan nama, deskripsi, dan parameter tool,
 * lalu menyerahkan hitungannya ke {@link Operation}. Ia bergantung pada interface,
 * bukan pada class konkret, dan objeknya disuntik lewat konstruktor (Dependency Inversion).
 */
@Component
public class KalkulatorTools {

    private final Operation addOperation;
    private final Operation multiplyOperation;

    public KalkulatorTools(
            @Qualifier("addOperation") Operation addOperation,
            @Qualifier("multiplyOperation") Operation multiplyOperation) {
        this.addOperation = addOperation;
        this.multiplyOperation = multiplyOperation;
    }

    @McpTool(name = "multiply", description = "Mengalikan dua angka")
    public double multiply(
            @McpToolParam(description = "Angka pertama", required = true) double a,
            @McpToolParam(description = "Angka kedua", required = true) double b) {
        return multiplyOperation.apply(a, b);
    }

    @McpTool(name = "add", description = "Menjumlahkan dua angka")
    public double add(
            @McpToolParam(description = "Angka pertama", required = true) double a,
            @McpToolParam(description = "Angka kedua", required = true) double b) {
        return addOperation.apply(a, b);
    }
}
