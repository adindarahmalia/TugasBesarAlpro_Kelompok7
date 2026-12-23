
package kelompok7;

public class FibonacciSearch {

    private int comparisonCount;

    // Konstruktor
    public FibonacciSearch() {
        comparisonCount = 0;
    }

    // Melakukan pencarian menggunakan Fibonacci Search
    public int search(int[] data, int target) {

        // Mengatur ulang jumlah perbandingan setiap pencarian
        comparisonCount = 0;

        if (data == null || data.length == 0) {
            return -1;
        }

        int n = data.length;

        // Menentukan tiga bilangan Fibonacci
        int fib2 = 0;
        int fib1 = 1;
        int fibM = fib2 + fib1;

        // Mencari bilangan Fibonacci terkecil
        // yang lebih besar atau sama dengan panjang data
        while (fibM < n) {

            fib2 = fib1;
            fib1 = fibM;
            fibM = fib2 + fib1;
        }

        // Offset menandai posisi terakhir yang dieliminasi
        int offset = -1;

        // Melakukan pencarian selama masih ada rentang data
        while (fibM > 1) {

            // Menentukan indeks pemeriksaan
            int i = Math.min(offset + fib2, n - 1);

            // Membandingkan nilai data dengan target
            comparisonCount++;

            int comparison = Integer.compare(data[i], target);

            if (comparison < 0) {

                // Nilai terlalu kecil, cari di sebelah kanan
                fibM = fib1;
                fib1 = fib2;
                fib2 = fibM - fib1;

                offset = i;

            } else if (comparison > 0) {

                // Nilai terlalu besar, cari di sebelah kiri
                fibM = fib2;
                fib1 = fib1 - fib2;
                fib2 = fibM - fib1;

            } else {

                // Target ditemukan
                return i;
            }
        }

        // Memeriksa satu elemen terakhir jika masih ada
        if (fib1 == 1 && offset + 1 < n) {

            comparisonCount++;

            if (data[offset + 1] == target) {
                return offset + 1;
            }
        }

        // Target tidak ditemukan
        return -1;
    }

    // Mengambil jumlah perbandingan
    public int getComparisonCount() {
        return comparisonCount;
    }
}
