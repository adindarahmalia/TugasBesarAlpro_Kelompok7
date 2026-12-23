
package kelompok7;

public class BinarySearch {

    private int comparisonCount;

    // Konstruktor
    public BinarySearch() {
        comparisonCount = 0;
    }

    // Melakukan pencarian menggunakan Binary Search
    public int search(int[] data, int target) {

        // Mengatur ulang jumlah perbandingan
        comparisonCount = 0;

        if (data == null || data.length == 0) {
            return -1;
        }

        // Menentukan batas pencarian
        int left = 0;
        int right = data.length - 1;

        // Mencari selama batas kiri belum melewati batas kanan
        while (left <= right) {

            // Menghitung indeks tengah
            int middle = left + (right - left) / 2;

            // Membandingkan elemen tengah dengan target
            comparisonCount++;

            int comparison = Integer.compare(
                    data[middle],
                    target
            );

            if (comparison == 0) {

                // Target ditemukan
                return middle;

            } else if (comparison < 0) {

                // Nilai tengah lebih kecil dari target
                // Pencarian dilanjutkan ke sebelah kanan
                left = middle + 1;

            } else {

                // Nilai tengah lebih besar dari target
                // Pencarian dilanjutkan ke sebelah kiri
                right = middle - 1;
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
