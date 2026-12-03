package id.ac.unai.pbo.mcp.prompt;

import io.modelcontextprotocol.spec.McpSchema.GetPromptResult;
import io.modelcontextprotocol.spec.McpSchema.PromptMessage;
import io.modelcontextprotocol.spec.McpSchema.Role;
import io.modelcontextprotocol.spec.McpSchema.TextContent;
import java.util.List;
import org.springframework.ai.mcp.annotation.McpArg;
import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

/** PROMPT: template instruksi yang bisa dipakai ulang. Berubah hanya kalau isi template berubah. */
@Component
public class RingkasNilaiPrompt {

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
