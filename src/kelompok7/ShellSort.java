
package kelompok7;

public class ShellSort {

    // Menyimpan jumlah perbandingan
    private static long comparisons;

    // Fungsi utama untuk memulai Shell Sort
    public static long sort(int[] data) {

        comparisons = 0;

        if (data == null || data.length <= 1) {
            return comparisons;
        }

        int n = data.length;

        // Menentukan gap awal
        for (int gap = n / 2; gap > 0; gap /= 2) {

            // Melakukan pengurutan berdasarkan gap
            for (int i = gap; i < n; i++) {

                int temp = data[i];
                int j = i;

                // Membandingkan elemen dengan jarak gap
                while (j >= gap) {

                    comparisons++;

                    if (data[j - gap] > temp) {

                        data[j] = data[j - gap];
                        j -= gap;

                    } else {

                        break;
                    }
                }

                // Memasukkan elemen ke posisi yang tepat
                data[j] = temp;
            }
        }

        return comparisons;
    }
}
