package id.ac.unai.pbo.mcp.resource;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class InfoKelasResourceTest {

    /** Isi resource tidak boleh berubah akibat refactor. */
    @Test
    void isiResourceTidakBerubah() {
        String diharapkan = "Mata kuliah: Pemrograman Berorientasi Objek (PBO)\n"
                + "Universitas Advent Indonesia\n"
                + "Bahasa: Java\n"
                + "Bobot nilai: Tugas 30%, UTS 30%, UAS 40%";

        assertEquals(diharapkan, new InfoKelasResource().infoKelas());
    }
}
