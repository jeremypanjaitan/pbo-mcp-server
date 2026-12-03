package id.ac.unai.pbo.mcp.resource;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

/** RESOURCE: data yang boleh dibaca AI. Berubah hanya kalau info kelas berubah. */
@Component
public class InfoKelasResource {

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
}
