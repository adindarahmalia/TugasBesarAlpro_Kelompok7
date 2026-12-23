
package kelompok7;

import java.util.Locale;

public class Experiment {

    // Ukuran data sesuai panduan
    private static final int[] DATA_SIZES = {
            100, 1000, 5000, 10000
    };

    // Jumlah pengulangan eksperimen
    private static final int REPETITIONS = 5;

    // Nilai di luar rentang 0-400
    // sehingga target dipastikan tidak ditemukan
    private static final int NOT_FOUND_TARGET = 401;

    // Menjalankan seluruh eksperimen searching
    public static void runSearchingExperiment() {

        // Membuat satu data utama berisi 10.000 elemen
        int[] mainData = DataGenerator.generateMainData();

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("              EKSPERIMEN SEARCHING");
        System.out.println("==============================================================");

        System.out.printf(
                "%-20s %-10s %-20s %-20s %-15s%n",
                "Algoritma",
                "Ukuran",
                "Posisi Target",
                "Rata-rata (ns)",
                "Perbandingan"
        );

        System.out.println("--------------------------------------------------------------------------");

        // Menguji seluruh ukuran data
        for (int size : DATA_SIZES) {

            // Mengambil data dari array utama
            int[] data = DataGenerator.getDataBySize(
                    mainData,
                    size
            );

            // Mengubah data menjadi ascending
            int[] sortedData =
                    DataGenerator.generateAscendingData(data);

            // Menentukan target dari posisi yang diminta
            int[] targets = {
                    sortedData[0],
                    sortedData[size / 2],
                    sortedData[size - 1],
                    NOT_FOUND_TARGET
            };

            String[] positions = {
                    "Awal",
                    "Tengah",
                    "Akhir",
                    "Tidak ditemukan"
            };

            // Menguji seluruh kondisi target
            for (int i = 0; i < targets.length; i++) {

                int target = targets[i];

                // Menguji Fibonacci Search
                runFibonacciExperiment(
                        sortedData,
                        target,
                        size,
                        positions[i]
                );

                // Menguji Binary Search
                runBinaryExperiment(
                        sortedData,
                        target,
                        size,
                        positions[i]
                );
            }

            System.out.println("--------------------------------------------------------------------------");
        }

        System.out.println("Eksperimen searching selesai.");
    }

    // Menguji Fibonacci Search
    private static void runFibonacciExperiment(
            int[] data,
            int target,
            int size,
            String position) {

        FibonacciSearch fibonacci = new FibonacciSearch();

        long totalTime = 0;
        long totalComparisons = 0;

        // Melakukan lima kali pengujian
        for (int i = 0; i < REPETITIONS; i++) {

            long startTime = System.nanoTime();

            int result = fibonacci.search(data, target);

            long endTime = System.nanoTime();

            // Menghitung waktu algoritma
            totalTime += endTime - startTime;

            // Mengumpulkan jumlah perbandingan
            totalComparisons +=
                    fibonacci.getComparisonCount();

            // Memeriksa kebenaran hasil di luar pengukuran waktu
            validateResult(data, target, result);
        }

        // Menghitung rata-rata waktu
        double averageTime =
                totalTime / (double) REPETITIONS;

        // Menghitung rata-rata perbandingan
        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        // Menampilkan hasil
        printResult(
                "Fibonacci Search",
                size,
                position,
                averageTime,
                averageComparisons
        );
    }

    // Menguji Binary Search
    private static void runBinaryExperiment(
            int[] data,
            int target,
            int size,
            String position) {

        BinarySearch binary = new BinarySearch();

        long totalTime = 0;
        long totalComparisons = 0;

        // Melakukan lima kali pengujian
        for (int i = 0; i < REPETITIONS; i++) {

            long startTime = System.nanoTime();

            int result = binary.search(data, target);

            long endTime = System.nanoTime();

            // Menghitung waktu algoritma
            totalTime += endTime - startTime;

            // Mengumpulkan jumlah perbandingan
            totalComparisons +=
                    binary.getComparisonCount();

            // Memeriksa kebenaran hasil di luar pengukuran waktu
            validateResult(data, target, result);
        }

        // Menghitung rata-rata waktu
        double averageTime =
                totalTime / (double) REPETITIONS;

        // Menghitung rata-rata perbandingan
        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        // Menampilkan hasil
        printResult(
                "Binary Search",
                size,
                position,
                averageTime,
                averageComparisons
        );
    }

    // Memvalidasi hasil pencarian
    private static void validateResult(
            int[] data,
            int target,
            int result) {

        if (result == -1) {

            // Jika hasil -1, pastikan target memang tidak ada
            for (int value : data) {

                if (value == target) {

                    throw new IllegalStateException(
                            "Target sebenarnya ada, tetapi tidak ditemukan."
                    );
                }
            }

        } else {

            // Memastikan indeks hasil masih dalam batas array
            if (result < 0 || result >= data.length) {

                throw new IllegalStateException(
                        "Indeks hasil pencarian tidak valid."
                );
            }

            // Memastikan nilai pada indeks sama dengan target
            if (data[result] != target) {

                throw new IllegalStateException(
                        "Nilai hasil pencarian tidak sesuai target."
                );
            }
        }
    }

    // Menampilkan hasil eksperimen
    private static void printResult(
            String algorithm,
            int size,
            String position,
            double averageTime,
            double averageComparisons) {

        System.out.printf(
                Locale.US,
                "%-20s %-10d %-20s %-20.2f %-15.2f%n",
                algorithm,
                size,
                position,
                averageTime,
                averageComparisons
        );
    }
}
