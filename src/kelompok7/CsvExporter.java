
package kelompok7;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class CsvExporter {

    private static final Path SORTING_FILE =
            Path.of("hasil_sorting.csv");

    private static final Path SEARCHING_FILE =
            Path.of("hasil_searching.csv");

    private CsvExporter() {
    }

    // Membuat file CSV untuk hasil sorting
    public static void initializeSortingFile() {
        writeHeader(
                SORTING_FILE,
                "Algoritma;Ukuran;Kondisi;Rata-rata Waktu (ns);Rata-rata Perbandingan"
        );
    }

    // Membuat file CSV untuk hasil searching
    public static void initializeSearchingFile() {
        writeHeader(
                SEARCHING_FILE,
                "Algoritma;Ukuran;Posisi Target;Rata-rata Waktu (ns);Rata-rata Perbandingan"
        );
    }

    // Menyimpan satu baris hasil sorting
    public static void writeSortingResult(
            String algorithm,
            int size,
            String condition,
            double averageTime,
            double averageComparisons) {

        String row = String.format(
                java.util.Locale.US,
                "%s;%d;%s;%.2f;%.2f",
                algorithm,
                size,
                condition,
                averageTime,
                averageComparisons
        );

        appendRow(SORTING_FILE, row);
    }

    // Menyimpan satu baris hasil searching
    public static void writeSearchingResult(
            String algorithm,
            int size,
            String position,
            double averageTime,
            double averageComparisons) {

        String row = String.format(
                java.util.Locale.US,
                "%s;%d;%s;%.2f;%.2f",
                algorithm,
                size,
                position,
                averageTime,
                averageComparisons
        );

        appendRow(SEARCHING_FILE, row);
    }

    // Menulis judul kolom CSV
    private static void writeHeader(Path file, String header) {
        try {
            Files.writeString(
                    file,
                    header + System.lineSeparator(),
                    StandardCharsets.UTF_8
            );
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    // Menambahkan baris ke file CSV
    private static void appendRow(Path file, String row) {
        try {
            Files.writeString(
                    file,
                    row + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
