# pbo-mcp-server

MCP server sederhana untuk praktikum PBO (Universitas Advent Indonesia).
Menyediakan tiga fitur MCP dalam satu class, [`KalkulatorTools.java`](src/main/java/id/ac/unai/pbo/mcp/KalkulatorTools.java):

| Fitur | Nama | Fungsi |
| --- | --- | --- |
| Tool | `multiply(a, b)` | mengalikan dua angka |
| Tool | `add(a, b)` | menjumlahkan dua angka |
| Resource | `kelas://pbo` | info singkat mata kuliah |
| Prompt | `ringkas-nilai` | template untuk meringkas daftar nilai |

Server berjalan **sendiri di komputer Anda** sebagai server web di
`http://localhost:8080/mcp`. Claude Code hanya menyambung ke sana sebagai klien.
Tidak perlu internet publik atau tunnel.

## Prasyarat

- IntelliJ IDEA dengan JDK 21. Kalau JDK Anda 17, ubah `<java.version>` di `pom.xml`.
- [Claude Code](https://code.claude.com/docs/en/overview). Di Windows, buka Command Prompt
  lalu jalankan `winget install Anthropic.ClaudeCode`, tutup dan buka lagi Command Prompt,
  cek dengan `claude --version`. Butuh paket Claude berbayar (Pro, Max, atau Team) atau
  akun Console; tidak tersedia di akun gratis.

## Langkah

1. **Clone** repo ini, lalu buka foldernya di IntelliJ.
2. **Jalankan server.** Buka `McpServerApplication.java`, klik tombol **Run** di samping `main`.
   Server hidup kalau konsol menampilkan `Tomcat started on port 8080`. Biarkan tetap berjalan.
   (Alternatif lewat terminal: `./mvnw spring-boot:run`.)
3. **Tambahkan ke Claude Code.** Di terminal baru:
   ```bash
   claude mcp add --transport http --scope user pbo-calculator http://localhost:8080/mcp
   ```
4. **Cek status:**
   ```bash
   claude mcp list
   ```
   Harus tampil `pbo-calculator: http://localhost:8080/mcp (HTTP) - ✔ Connected`.
5. **Coba.** Jalankan `claude`, lalu tanyakan: *"Berapa hasil 100 dikali 25?"*.
   Claude Code akan memakai tool `multiply`. Ketik `@` untuk melihat Resource, dan `/` untuk
   melihat Prompt.

Menghapus server dari Claude Code: `claude mcp remove pbo-calculator --scope user`.

## Kalau tidak jalan

- `✘ Failed to connect` (`ECONNREFUSED`): server belum jalan di IntelliJ, atau sudah berhenti.
- `Port 8080 was already in use`: ada program lain di port 8080. Hentikan, atau ganti
  `server.port` di `application.properties` dan URL di perintah `claude mcp add`.
- Tool baru tidak muncul setelah kode diubah: Stop lalu Run ulang server, lalu mulai ulang `claude`.

## Catatan teknis

- Server hanya menerima koneksi dari komputer ini (`server.address=127.0.0.1`).
- Untuk latihan: tulis method baru ber-`@McpTool` di `KalkulatorTools`, restart server, lalu
  mulai ulang `claude`.
