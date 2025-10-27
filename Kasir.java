import java.util.Scanner;

/**
 * Kelas Kasir mensimulasikan sistem kasir sederhana
 * untuk menghitung total belanja dan menerapkan diskon berjenjang.
 * Program menerima input harga item dari pengguna hingga pengguna memasukkan -1.
 * * @author [Ganti dengan Nama Anda]
 * @version 1.0
 */
public class Kasir {

    /**
     * Metode utama untuk menjalankan aplikasi Kasir.
     * Mengelola input pengguna dan menampilkan hasil akhir.
     * * @param args Argumen baris perintah (tidak digunakan dalam program ini).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Sistem Kasir V1 ===");

        double totalBelanja = hitungTotalBelanja(scanner);
        double diskon = hitungDiskon(totalBelanja);
        double totalBayar = totalBelanja - diskon;

        cetakStruk(totalBelanja, diskon, totalBayar);

        scanner.close();
    }

    /**
     * Menghitung total akumulasi harga semua item yang dimasukkan pengguna.
     * Proses input diulang hingga pengguna memasukkan -1.
     * * @param scanner Objek Scanner yang digunakan untuk membaca input dari konsol.
     * @return Total belanja akumulasi dari semua item yang dimasukkan.
     */
    public static double hitungTotalBelanja(Scanner scanner) {
        double total = 0;
        while (true) {
            System.out.print("Masukkan harga item (atau -1 untuk selesai): ");
            double harga = scanner.nextDouble();

            if (harga == -1) {
                break;
            }
            if (harga < 0) {
                System.out.println("Harga tidak boleh negatif.");
                continue;
            }
            total += harga;
        }
        return total;
    }

    /**
     * Menerapkan dan menghitung diskon berdasarkan total belanja awal.
     * * Logika Diskon:
     * - Diskon 25% jika total belanja > Rp300.000.
     * - Diskon 10% jika total belanja > Rp100.000 dan <= Rp300.000.
     * - Diskon 0% jika total belanja <= Rp100.000.
     * * @param totalBelanja Total belanja awal sebelum diskon.
     * @return Nilai diskon yang diterima (dalam mata uang).
     */
    public static double hitungDiskon(double totalBelanja) {
        double diskon = 0;

        if (totalBelanja > 300000) {
            diskon = totalBelanja * 0.25;
        } else if (totalBelanja > 100000) {
            diskon = totalBelanja * 0.10;
        }

        return diskon;
    }

    /**
     * Mencetak struk transaksi ke konsol, menampilkan rincian belanja dan pembayaran.
     * * @param totalBelanja Total belanja awal sebelum diskon.
     * @param diskon Nilai diskon yang diterima.
     * @param totalBayar Total akhir yang harus dibayar setelah dikurangi diskon.
     */
    public static void cetakStruk(double totalBelanja, double diskon, double totalBayar) {
        System.out.println("\n--- Struk ---");
        System.out.println("Total Belanja Awal: " + totalBelanja);
        System.out.println("Diskon Diterima: " + diskon);
        System.out.println("-------------------------");
        System.out.println("TOTAL DIBAYAR: " + totalBayar);
    }
}