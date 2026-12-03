package id.ac.unai.pbo.mcp.prompt;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.modelcontextprotocol.spec.McpSchema.GetPromptResult;
import io.modelcontextprotocol.spec.McpSchema.Role;
import io.modelcontextprotocol.spec.McpSchema.TextContent;
import org.junit.jupiter.api.Test;

class RingkasNilaiPromptTest {

    /** Isi prompt tidak boleh berubah akibat refactor. */
    @Test
    void isiPromptTidakBerubah() {
        GetPromptResult hasil = new RingkasNilaiPrompt().ringkasNilai("80, 75, 90");

        assertEquals("Ringkasan nilai", hasil.description());
        assertEquals(1, hasil.messages().size());
        assertEquals(Role.USER, hasil.messages().get(0).role());

        String diharapkan = "Hitung rata-rata, nilai tertinggi, dan nilai terendah dari daftar nilai berikut, "
                + "lalu beri satu kalimat komentar: 80, 75, 90";
        TextContent isi = (TextContent) hasil.messages().get(0).content();
        assertEquals(diharapkan, isi.text());
    }
}
