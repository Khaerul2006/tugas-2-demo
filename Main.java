import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Ayam", "Ayam Bakar", "Teh Manis", "Es Jeruk"};
        int[] harga = {15000, 12000, 18000, 5000, 7000};

        System.out.println("SELAMAT DATANG DI RESTORAN");
        boolean lanjut = true;
        int total = 0;

        while (lanjut) {
            System.out.println("\nDaftar Menu:");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i + 1) + ". " + menu[i] + " - Rp " + harga[i]);
            }

            System.out.print("Pilih nomor menu: ");
            int pilihan = input.nextInt();
            System.out.print("Jumlah: ");
            int jumlah = input.nextInt();

            int subtotal = harga[pilihan - 1] * jumlah;
            total = total + subtotal;

            System.out.println(menu[pilihan - 1] + " x" + jumlah + " = Rp " + subtotal);

            System.out.print("Tambah pesanan lagi? (y/n): ");
            lanjut = input.next().equalsIgnoreCase("y");
        }

        System.out.println("\n===== NOTA PEMBAYARAN =====");
        System.out.println("Total yang harus dibayar: Rp " + total);
        System.out.println("===========================");
        input.close();
    }
}