package id.ac.unai.pbo.mcp;

import io.modelcontextprotocol.spec.McpSchema.GetPromptResult;
import io.modelcontextprotocol.spec.McpSchema.PromptMessage;
import io.modelcontextprotocol.spec.McpSchema.Role;
import io.modelcontextprotocol.spec.McpSchema.TextContent;
import java.util.List;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

/**
 * Satu class biasa yang menyediakan ketiga fitur MCP:
 * Tool (aksi), Resource (data), dan Prompt (template instruksi).
 */
@Component
public class KalkulatorTools {

    // ===== TOOL: fungsi yang boleh dipanggil AI =====

    @McpTool(name = "multiply", description = "Mengalikan dua angka")
    public double multiply(
            @McpToolParam(description = "Angka pertama", required = true) double a,
            @McpToolParam(description = "Angka kedua", required = true) double b) {
        return a * b;
    }

    @McpTool(name = "add", description = "Menjumlahkan dua angka")
    public double add(
            @McpToolParam(description = "Angka pertama", required = true) double a,
            @McpToolParam(description = "Angka kedua", required = true) double b) {
        return a + b;
    }

    // ===== RESOURCE: data yang boleh dibaca AI =====

    @McpResource(
            uri = "kelas://pbo",
            name = "Info Kelas PBO",
            description = "Informasi singkat mata kuliah Pemrograman Berorientasi Objek")
    public String infoKelas() {
        return "Mata kuliah: Pemrograman Berorientasi Objek (PBO)\n"
                + "Universitas Advent Indonesia\n"
                + "Bahasa: Java\n"
                + "Bobot nilai: Tugas 30%, UTS 30%, UAS 40%";
    }

    // ===== PROMPT: template instruksi yang bisa dipakai ulang =====

    @McpPrompt(name = "ringkas-nilai", description = "Template untuk meringkas daftar nilai mahasiswa")
    public GetPromptResult ringkasNilai(
            @McpArg(name = "daftarNilai", description = "Daftar nilai, mis. 80, 75, 90", required = true)
                    String daftarNilai) {
        String instruksi = "Hitung rata-rata, nilai tertinggi, dan nilai terendah dari daftar nilai berikut, "
                + "lalu beri satu kalimat komentar: " + daftarNilai;
        return GetPromptResult.builder(
                        List.of(new PromptMessage(Role.USER, TextContent.builder(instruksi).build())))
                .description("Ringkasan nilai")
                .build();
    }
}
