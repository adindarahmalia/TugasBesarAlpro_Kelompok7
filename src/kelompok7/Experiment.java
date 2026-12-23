
package kelompok7;

import java.util.Arrays;
import java.util.Locale;

public class Experiment {

    // Ukuran data sesuai panduan tugas
    private static final int[] DATA_SIZES = {
            100, 1000, 5000, 10000
    };

    // Jumlah pengulangan setiap eksperimen
    private static final int REPETITIONS = 5;

    // Target di luar rentang data 0-400
    private static final int NOT_FOUND_TARGET = 401;

    // ==========================================
    // EKSPERIMEN SORTING
    // ==========================================

    public static void runSortingExperiment() {

        int[] mainData = DataGenerator.generateMainData();
        CsvExporter.initializeSortingFile();

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("                    EKSPERIMEN SORTING");
        System.out.println("==============================================================");

        System.out.printf(
                "%-15s %-10s %-15s %-20s %-15s%n",
                "Algoritma",
                "Ukuran",
                "Kondisi",
                "Rata-rata (ns)",
                "Perbandingan"
        );

        System.out.println("--------------------------------------------------------------------------");

        for (int size : DATA_SIZES) {

            // Mengambil data sesuai ukuran
            int[] baseData = DataGenerator.getDataBySize(
                    mainData,
                    size
            );

            // Menyiapkan tiga kondisi data
            int[][] datasets = {
                    DataGenerator.copyData(baseData),
                    DataGenerator.generateAscendingData(baseData),
                    DataGenerator.generateDescendingData(baseData)
            };

            String[] conditions = {
                    "Random",
                    "Ascending",
                    "Descending"
            };

            // Menguji setiap kondisi
            for (int i = 0; i < datasets.length; i++) {

                int[] originalData = datasets[i];

                // Menyiapkan hasil pengurutan yang diharapkan
                int[] expectedData = DataGenerator.copyData(originalData);
                Arrays.sort(expectedData);

                // Menguji Quick Sort
                runQuickSortExperiment(
                        originalData,
                        expectedData,
                        size,
                        conditions[i]
                );

                // Menguji Shell Sort
                runShellSortExperiment(
                        originalData,
                        expectedData,
                        size,
                        conditions[i]
                );
            }

            System.out.println("--------------------------------------------------------------------------");
        }

        System.out.println("Eksperimen sorting selesai.");
    }

    // Mengukur performa Quick Sort
    private static void runQuickSortExperiment(
            int[] originalData,
            int[] expectedData,
            int size,
            String condition) {

        long totalTime = 0;
        long totalComparisons = 0;

        // Pemanasan algoritma sebelum pengukuran
        int[] warmUpData = DataGenerator.copyData(originalData);
        QuickSort.sort(warmUpData);

        for (int i = 0; i < REPETITIONS; i++) {

            // Membuat salinan sebelum pengukuran waktu
            int[] copy = DataGenerator.copyData(originalData);

            long startTime = System.nanoTime();

            long comparisons = QuickSort.sort(copy);

            long endTime = System.nanoTime();

            totalTime += endTime - startTime;
            totalComparisons += comparisons;

            // Validasi dilakukan di luar pengukuran waktu
            validateSortingResult(copy, expectedData);
        }

        double averageTime = totalTime / (double) REPETITIONS;
        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        printSortingResult(
                "Quick Sort",
                size,
                condition,
                averageTime,
                averageComparisons
        );

        CsvExporter.writeSortingResult(
                "Quick Sort",
                size,
                condition,
                averageTime,
                averageComparisons
        );
    }

    // Mengukur performa Shell Sort
    private static void runShellSortExperiment(
            int[] originalData,
            int[] expectedData,
            int size,
            String condition) {

        long totalTime = 0;
        long totalComparisons = 0;

        // Pemanasan algoritma sebelum pengukuran
        int[] warmUpData = DataGenerator.copyData(originalData);
        ShellSort.sort(warmUpData);

        for (int i = 0; i < REPETITIONS; i++) {

            // Membuat salinan sebelum pengukuran waktu
            int[] copy = DataGenerator.copyData(originalData);

            long startTime = System.nanoTime();

            long comparisons = ShellSort.sort(copy);

            long endTime = System.nanoTime();

            totalTime += endTime - startTime;
            totalComparisons += comparisons;

            // Validasi dilakukan di luar pengukuran waktu
            validateSortingResult(copy, expectedData);
        }

        double averageTime = totalTime / (double) REPETITIONS;
        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        printSortingResult(
                "Shell Sort",
                size,
                condition,
                averageTime,
                averageComparisons
        );

        CsvExporter.writeSortingResult(
                "Shell Sort",
                size,
                condition,
                averageTime,
                averageComparisons
        );
    }

    // Memastikan hasil sorting benar dan semua elemen tetap ada
    private static void validateSortingResult(
            int[] result,
            int[] expectedData) {

        if (!Arrays.equals(result, expectedData)) {
            throw new IllegalStateException(
                    "Hasil sorting tidak sesuai."
            );
        }
    }

    // Menampilkan hasil sorting
    private static void printSortingResult(
            String algorithm,
            int size,
            String condition,
            double averageTime,
            double averageComparisons) {

        System.out.printf(
                Locale.US,
                "%-15s %-10d %-15s %-20.2f %-15.2f%n",
                algorithm,
                size,
                condition,
                averageTime,
                averageComparisons
        );
    }

    // ==========================================
    // EKSPERIMEN SEARCHING
    // ==========================================

    public static void runSearchingExperiment() {

        int[] mainData = DataGenerator.generateMainData();
        CsvExporter.initializeSearchingFile();

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("                   EKSPERIMEN SEARCHING");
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

        for (int size : DATA_SIZES) {

            // Mengambil data sesuai ukuran
            int[] data = DataGenerator.getDataBySize(
                    mainData,
                    size
            );

            // Searching membutuhkan data ascending
            int[] sortedData =
                    DataGenerator.generateAscendingData(data);

            // Menentukan target dari posisi yang ditentukan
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

            for (int i = 0; i < targets.length; i++) {

                int target = targets[i];

                // Menguji Fibonacci Search
                runFibonacciExperiment(
                        sortedData,
                        target,
                        size,
                        positions[i]
                );

                // Menguji Binary Search dengan target yang sama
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

    // Mengukur performa Fibonacci Search
    private static void runFibonacciExperiment(
            int[] data,
            int target,
            int size,
            String position) {

        FibonacciSearch fibonacci = new FibonacciSearch();

        long totalTime = 0;
        long totalComparisons = 0;

        // Pemanasan algoritma sebelum pengukuran
        fibonacci.search(data, target);

        for (int i = 0; i < REPETITIONS; i++) {

            long startTime = System.nanoTime();

            int result = fibonacci.search(data, target);

            long endTime = System.nanoTime();

            totalTime += endTime - startTime;

            totalComparisons += fibonacci.getComparisonCount();

            // Validasi di luar pengukuran waktu
            validateResult(data, target, result);
        }

        double averageTime = totalTime / (double) REPETITIONS;

        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        printSearchingResult(
                "Fibonacci Search",
                size,
                position,
                averageTime,
                averageComparisons
        );

        CsvExporter.writeSearchingResult(
                "Fibonacci Search",
                size,
                position,
                averageTime,
                averageComparisons
        );
    }

    // Mengukur performa Binary Search
    private static void runBinaryExperiment(
            int[] data,
            int target,
            int size,
            String position) {

        BinarySearch binary = new BinarySearch();

        long totalTime = 0;
        long totalComparisons = 0;

        // Pemanasan algoritma sebelum pengukuran
        binary.search(data, target);

        for (int i = 0; i < REPETITIONS; i++) {

            long startTime = System.nanoTime();

            int result = binary.search(data, target);

            long endTime = System.nanoTime();

            totalTime += endTime - startTime;

            totalComparisons += binary.getComparisonCount();

            // Validasi di luar pengukuran waktu
            validateResult(data, target, result);
        }

        double averageTime = totalTime / (double) REPETITIONS;

        double averageComparisons =
                totalComparisons / (double) REPETITIONS;

        printSearchingResult(
                "Binary Search",
                size,
                position,
                averageTime,
                averageComparisons
        );

        CsvExporter.writeSearchingResult(
                "Binary Search",
                size,
                position,
                averageTime,
                averageComparisons
        );
    }

    // Memastikan hasil searching benar
    private static void validateResult(
            int[] data,
            int target,
            int result) {

        if (result == -1) {

            // Pastikan target memang tidak ada
            for (int value : data) {

                if (value == target) {
                    throw new IllegalStateException(
                            "Target sebenarnya ada, tetapi tidak ditemukan."
                    );
                }
            }

        } else {

            // Memastikan indeks berada dalam batas array
            if (result < 0 || result >= data.length) {
                throw new IllegalStateException(
                        "Indeks hasil pencarian tidak valid."
                );
            }

            // Memastikan nilai yang ditemukan sesuai target
            if (data[result] != target) {
                throw new IllegalStateException(
                        "Nilai hasil pencarian tidak sesuai target."
                );
            }
        }
    }

    // Menampilkan hasil searching
    private static void printSearchingResult(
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
