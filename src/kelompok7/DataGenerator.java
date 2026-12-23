
package kelompok7;

import java.util.Arrays;
import java.util.Random;

public class DataGenerator {

    // Konfigurasi data sesuai panduan tugas
    private static final int TOTAL_DATA = 10000;
    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 400;
    private static final long SEED = 42;

    // Mencegah class dibuat menjadi objek
    private DataGenerator() {
    }

    // Membuat satu array utama berisi 10.000 data acak
    public static int[] generateMainData() {

        int[] data = new int[TOTAL_DATA];

        Random random = new Random(SEED);

        for (int i = 0; i < data.length; i++) {

            data[i] = MIN_VALUE
                    + random.nextInt(MAX_VALUE - MIN_VALUE + 1);
        }

        return data;
    }

    // Mengambil sejumlah data dari bagian awal array utama
    public static int[] getDataBySize(int[] mainData, int size) {

        if (mainData == null) {
            throw new IllegalArgumentException(
                    "Data utama tidak boleh null."
            );
        }

        if (size <= 0 || size > mainData.length) {
            throw new IllegalArgumentException(
                    "Ukuran data tidak valid."
            );
        }

        return Arrays.copyOf(mainData, size);
    }

    // Membuat salinan array
    public static int[] copyData(int[] data) {

        if (data == null) {
            throw new IllegalArgumentException(
                    "Data tidak boleh null."
            );
        }

        return Arrays.copyOf(data, data.length);
    }

    // Mengurutkan salinan data secara ascending
    public static int[] generateAscendingData(int[] data) {

        int[] result = copyData(data);

        Arrays.sort(result);

        return result;
    }

    // Mengurutkan salinan data secara descending
    public static int[] generateDescendingData(int[] data) {

        int[] result = generateAscendingData(data);

        int left = 0;
        int right = result.length - 1;

        while (left < right) {

            int temp = result[left];

            result[left] = result[right];

            result[right] = temp;

            left++;
            right--;
        }

        return result;
    }
}
