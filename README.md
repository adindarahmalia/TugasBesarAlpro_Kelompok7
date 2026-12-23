# Tugas Besar Algoritma dan Pemrograman

## Analisis Perbandingan Algoritma Sorting dan Searching

<p align="center">
  **Kelompok 7 — Kelas E**
</p>

Repository ini merupakan proyek Tugas Besar mata kuliah **Algoritma dan Pemrograman** yang berfokus pada implementasi serta analisis perbandingan algoritma pengurutan (*sorting*) dan pencarian (*searching*) menggunakan bahasa pemrograman Java.

## Akses Proyek

Proyek ini dapat diakses melalui dua platform berikut:

| Platform | Tautan | Keterangan |
|---|---|---|
| GitHub | [Repository Kelompok 7](https://github.com/adindarahmalia/TugasBesarAlpro_Kelompok7) | Source code dan dokumentasi proyek |
| Google Colab | [Buka Notebook Google Colab](https://colab.research.google.com/drive/141Uipvq-1xfbMgNr042dJ01p_SNXISLT?usp=sharing) | Menjalankan dan menguji program secara online |

**Panduan menjalankan melalui Google Colab:**

1. Buka notebook Google Colab melalui tautan di atas.
2. Hubungkan notebook ke runtime Google Colab.
3. Jalankan setiap sel secara berurutan dari awal hingga akhir.
4. Program akan mengunduh source code dari repository GitHub branch `master`, melakukan kompilasi, dan menjalankan eksperimen.
5. Periksa hasil pengujian dan file CSV yang dihasilkan.

## Informasi Proyek

| Keterangan | Detail |
|---|---|
| Mata Kuliah | Algoritma dan Pemrograman |
| Kelompok | 7 |
| Kelas | E |
| Studi Kasus | Manajemen Data Mahasiswa |
| Bahasa Pemrograman | Java |
| Versi Java | Java 21 atau lebih baru |

## Anggota Kelompok

1. **Adinda Rahmalia Jelita**
2. **Raafi Achmad Rizan**

## Deskripsi Proyek

Proyek ini mengimplementasikan empat algoritma untuk mengolah dan mencari data mahasiswa berdasarkan nilai numerik yang merepresentasikan IPK.

Nilai IPK dikonversi ke bilangan bulat dengan cara mengalikan nilai IPK dengan 100. Sebagai contoh, IPK 3,75 direpresentasikan menjadi 375.

Pengujian dilakukan untuk mengetahui perbedaan kinerja setiap algoritma berdasarkan waktu eksekusi dan jumlah perbandingan elemen.

## Algoritma yang Digunakan

### 1. Sorting (Pengurutan)

- **Quick Sort** — Mengurutkan data menggunakan pendekatan pembagian berdasarkan elemen pivot.
- **Shell Sort** — Mengurutkan data dengan membandingkan elemen berdasarkan jarak (*gap*) yang semakin mengecil.

### 2. Searching (Pencarian)

- **Binary Search** — Mencari elemen pada data yang telah terurut dengan membagi ruang pencarian menjadi dua bagian.
- **Fibonacci Search** — Mencari elemen pada data terurut menggunakan pembagian berdasarkan bilangan Fibonacci.

## Struktur Proyek

```text
TugasBesarAlpro_Kelompok7/
│
├── src/
│   └── kelompok7/
│       ├── Main.java
│       ├── DataGenerator.java
│       ├── QuickSort.java
│       ├── ShellSort.java
│       ├── BinarySearch.java
│       ├── FibonacciSearch.java
│       ├── Experiment.java
│       └── CsvExporter.java
│
├── hasil_sorting.csv
├── hasil_searching.csv
├── README.md
└── .gitignore
```

## Teknologi dan Tools

- **Java** — Bahasa pemrograman utama.
- **IntelliJ IDEA** — Lingkungan pengembangan program.
- **Google Colab** — Lingkungan untuk menjalankan dan menguji proyek secara online.
- **Git dan GitHub** — Pengelolaan versi serta penyimpanan kode sumber.

## Cara Menjalankan Program

### Persyaratan

Pastikan perangkat telah memiliki:
- Java Development Kit (JDK) versi 21 atau lebih baru.
- Git, jika ingin mengambil proyek melalui repository.

### 1. Clone Repository

```bash
git clone -b master https://github.com/adindarahmalia/TugasBesarAlpro_Kelompok7.git
```

### 2. Masuk ke Folder Proyek

```bash
cd TugasBesarAlpro_Kelompok7
```

### 3. Kompilasi Program

```bash
javac -d out src/kelompok7/*.java
```

### 4. Jalankan Program

```bash
java -cp out kelompok7.Main
```

Program akan menjalankan pengujian algoritma sorting dan searching, menampilkan hasil eksperimen, serta menghasilkan file CSV.

## Metodologi Eksperimen

Pengujian dilakukan dengan beberapa ketentuan berikut:

| Parameter | Keterangan |
|---|---|
| Ukuran data | 100, 1.000, 5.000, dan 10.000 elemen |
| Rentang nilai | 0–400 |
| Seed random | 42 |
| Urutan sorting | Ascending |
| Kondisi data sorting | Random, Ascending, Descending |
| Posisi target searching | Awal, Tengah, Akhir, Tidak ditemukan |
| Pengulangan | Minimal 5 kali |
| Pengukuran waktu | `System.nanoTime()` |

### Parameter Evaluasi

Kinerja algoritma dianalisis berdasarkan dua parameter utama:

1. **Waktu Eksekusi** — Mengukur waktu yang dibutuhkan algoritma untuk menyelesaikan proses dalam satuan nanodetik (*nanoseconds*).
2. **Jumlah Perbandingan** — Menghitung banyaknya perbandingan elemen yang dilakukan selama proses pengurutan atau pencarian.

Hasil pengujian menggunakan nilai rata-rata dari lima kali pengulangan.

## Hasil Eksperimen

Hasil eksperimen disimpan dalam dua file CSV:

| File | Isi |
|---|---|
| `hasil_sorting.csv` | Hasil pengujian Quick Sort dan Shell Sort |
| `hasil_searching.csv` | Hasil pengujian Binary Search dan Fibonacci Search |

File CSV dapat dibuka menggunakan Microsoft Excel atau aplikasi pengolah spreadsheet lainnya untuk mempermudah analisis dan visualisasi data.

## Tujuan Proyek

1. Mengimplementasikan algoritma Quick Sort dan Shell Sort.
2. Mengimplementasikan algoritma Binary Search dan Fibonacci Search.
3. Mengukur waktu eksekusi dan jumlah perbandingan setiap algoritma.
4. Menganalisis kinerja algoritma berdasarkan variasi ukuran dan kondisi data.
5. Membandingkan hasil eksperimen untuk memahami karakteristik masing-masing algoritma.

## Repository

**GitHub:**  
https://github.com/adindarahmalia/TugasBesarAlpro_Kelompok7

**Colab:**
https://colab.research.google.com/drive/141Uipvq-1xfbMgNr042dJ01p_SNXISLT?usp=sharing

---

<p align="center">
  **Tugas Besar Algoritma dan Pemrograman — Kelompok 7, Kelas E**
</p>
