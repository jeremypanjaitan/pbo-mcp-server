# pbo-mcp-server

MCP server sederhana untuk praktikum PBO (Universitas Advent Indonesia).
Menyediakan tiga fitur MCP, masing-masing di class sendiri (disusun mengikuti prinsip SOLID,
lihat bagian [Penerapan SOLID](#penerapan-solid)):

| Fitur | Nama | Fungsi | Class |
| --- | --- | --- | --- |
| Tool | `multiply(a, b)` | mengalikan dua angka | [`KalkulatorTools`](src/main/java/id/ac/unai/pbo/mcp/tool/KalkulatorTools.java) |
| Tool | `add(a, b)` | menjumlahkan dua angka | [`KalkulatorTools`](src/main/java/id/ac/unai/pbo/mcp/tool/KalkulatorTools.java) |
| Resource | `kelas://pbo` | info singkat mata kuliah | [`InfoKelasResource`](src/main/java/id/ac/unai/pbo/mcp/resource/InfoKelasResource.java) |
| Prompt | `ringkas-nilai` | template untuk meringkas daftar nilai | [`RingkasNilaiPrompt`](src/main/java/id/ac/unai/pbo/mcp/prompt/RingkasNilaiPrompt.java) |

Server berjalan **sendiri di komputer Anda** sebagai server web di
`http://localhost:8080/mcp`. Claude Desktop menyambung lewat **custom connector**, dan karena
connector dipanggil dari cloud Anthropic, server Anda diberi alamat publik sementara oleh
**Cloudflare Tunnel** (`cloudflared`).

## Prasyarat

- IntelliJ IDEA dengan JDK 21. Kalau JDK Anda 17, ubah `<java.version>` di `pom.xml`.
- [Claude Desktop](https://claude.com/download), sudah login. Akun gratis cukup, tapi dibatasi
  satu custom connector.
- `cloudflared`. Di Windows, buka Command Prompt lalu jalankan
  `winget install --id Cloudflare.cloudflared`, tutup dan buka lagi Command Prompt, cek dengan
  `cloudflared --version`. Tanpa akun Cloudflare.

## Langkah

1. **Clone** repo ini, lalu buka foldernya di IntelliJ.
2. **Jalankan server.** Buka `McpServerApplication.java`, klik tombol **Run** di samping `main`.
   Server hidup kalau konsol menampilkan `Tomcat started on port 8080`. Biarkan tetap berjalan.
   (Alternatif lewat terminal: `./mvnw spring-boot:run`.)
3. **Jalankan tunnel.** Di Command Prompt baru:
   ```text
   cloudflared tunnel --url http://127.0.0.1:8080
   ```
   Salin alamat `https://xxxx.trycloudflare.com` yang muncul. Biarkan jendela ini terbuka.
4. **Tambahkan custom connector** di Claude Desktop: menu *Plugins* di sidebar kiri → *Add* →
   *Add custom connector*. Isi nama `pbo-calculator` dan alamat tunnel **diakhiri `/mcp`**
   (`https://xxxx.trycloudflare.com/mcp`, tanpa nomor port). Pada autentikasi pilih **No sign in**,
   lalu **Add**.
5. **Coba.** Mulai percakapan baru, aktifkan connector lewat tombol **+** → *Connectors*, lalu
   tanyakan: *"Berapa hasil 100 dikali 25?"*.

## Kalau tidak jalan

- Claude gagal menyambung: pastikan IntelliJ masih menampilkan server hidup dan jendela
  `cloudflared` masih terbuka.
- Tunnel tidak mau terhubung (pesan soal port `7844`): jaringan memblokir port 7844 yang dipakai
  cloudflared. Pindah jaringan, mis. hotspot HP.
- Dulu berhasil, sekarang tidak: tunnel dijalankan ulang, jadi alamatnya berubah. Hapus connector
  lama, tambahkan lagi dengan alamat baru.
- `Port 8080 was already in use`: ada program lain di port 8080. Hentikan, atau ganti
  `server.port` di `application.properties` dan alamat di perintah `cloudflared`.
- Tool baru tidak muncul setelah kode diubah: Stop lalu Run ulang server (tunnel tidak perlu
  diulang), lalu mulai percakapan baru.

## Keamanan

Selama tunnel hidup, siapa pun yang tahu alamat acaknya bisa memanggil server ini tanpa login.
Tool praktikum aman (hanya berhitung dan membaca teks), tapi **tutup jendela `cloudflared` setelah
selesai** dan hapus connector-nya.

## Penerapan SOLID

Struktur kode (`src/main/java/id/ac/unai/pbo/mcp/`):

```text
operation/  Operation (interface), AddOperation, MultiplyOperation   -> logika hitung
tool/       KalkulatorTools                                          -> pintu MCP untuk tool
resource/   InfoKelasResource                                        -> pintu MCP untuk resource
prompt/     RingkasNilaiPrompt                                       -> pintu MCP untuk prompt
```

| Prinsip | Penerapan di kode |
| --- | --- |
| **S**ingle Responsibility | Tiap class punya satu alasan untuk berubah: tool, resource, prompt, dan tiap operasi hitung dipisah. |
| **O**pen/Closed | Operasi baru (mis. pengurangan) cukup berupa class baru yang mengimplementasikan `Operation`. `AddOperation` dan `MultiplyOperation` tidak perlu diedit. |
| **L**iskov Substitution | Semua `Operation` bisa saling menggantikan karena memenuhi kontrak yang sama: murni, tanpa efek samping, input sama menghasilkan hasil sama. `OperationTest` menguji kontrak ini untuk setiap implementasi. |
| **I**nterface Segregation | `Operation` hanya punya satu method, `apply`. Urusan MCP (nama tool, deskripsi) tidak masuk ke interface itu. |
| **D**ependency Inversion | `KalkulatorTools` bergantung pada interface `Operation`, bukan pada `AddOperation`/`MultiplyOperation`. Objeknya disuntik Spring lewat konstruktor, sehingga di test cukup diganti lambda. |

**Batasnya:** OCP di sini berlaku untuk logika hitung. Agar operasi baru muncul sebagai tool MCP,
masih perlu menambah satu method `@McpTool` di `KalkulatorTools`. Mendaftarkan tool otomatis dari
semua `Operation` bisa dilakukan, tapi sengaja tidak dipakai agar kode tetap mudah dibaca.

## Catatan teknis

- Server hanya menerima koneksi dari komputer ini (`server.address=127.0.0.1`), karena itu
  tunnel diarahkan ke `127.0.0.1`.
- Untuk latihan menambah operasi baru: (1) buat class `XxxOperation implements Operation` dengan
  `@Component`, (2) suntikkan ke `KalkulatorTools` dan tambahkan method `@McpTool` yang
  memanggilnya, (3) tambahkan ke `semuaOperasi()` di `OperationTest`, (4) restart server, lalu
  mulai percakapan baru di Claude Desktop.
- Menjalankan test: `./mvnw test`.
