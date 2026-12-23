
package kelompok7;

public class QuickSort {

    // Menyimpan jumlah perbandingan
    private static long comparisons;

    // Fungsi utama untuk memulai Quick Sort
    public static long sort(int[] data) {

        comparisons = 0;

        if (data == null || data.length <= 1) {
            return comparisons;
        }

        quickSort(data, 0, data.length - 1);

        return comparisons;
    }

    // Fungsi rekursif Quick Sort
    private static void quickSort(int[] data, int low, int high) {

        if (low >= high) {
            return;
        }

        // Memilih pivot dari elemen tengah
        int pivot = data[low + (high - low) / 2];

        // Batas partisi tiga arah
        int left = low;
        int current = low;
        int right = high;

        while (current <= right) {

            // Membandingkan data dengan pivot
            comparisons++;

            if (data[current] < pivot) {

                swap(data, left, current);
                left++;
                current++;

            } else {

                // Membandingkan data dengan pivot
                comparisons++;

                if (data[current] > pivot) {

                    swap(data, current, right);
                    right--;

                } else {

                    current++;

                }
            }
        }

        // Mengurutkan bagian kiri
        quickSort(data, low, left - 1);

        // Mengurutkan bagian kanan
        quickSort(data, right + 1, high);
    }

    // Fungsi untuk menukar dua elemen
    private static void swap(int[] data, int i, int j) {

        int temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }
}

