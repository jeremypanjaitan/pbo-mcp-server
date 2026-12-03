package id.ac.unai.pbo.mcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Titik masuk server. Tidak perlu diubah.
 * Tool ada di package tool, resource di package resource, prompt di package prompt,
 * dan logika hitungnya di package operation.
 */
@SpringBootApplication
public class McpServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpServerApplication.class, args);
    }
}
