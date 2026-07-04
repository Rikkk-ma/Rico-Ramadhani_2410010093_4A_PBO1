package lalapanseleramalam;

import java.util.Scanner;

public class Transaksi {

    private Menu[] daftarMenu = new Menu[100];
    private int[] jumlahPesanan = new int[100];
    private int jumlahData = 0;

    Scanner input = new Scanner(System.in);

    // Menambahkan pesanan
    public void tambahPesanan(Menu menu, int jumlah) {

        if (jumlah <= 0) {
            System.out.println("Jumlah pesanan harus lebih dari 0.");
            return;
        }

        daftarMenu[jumlahData] = menu;
        jumlahPesanan[jumlahData] = jumlah;
        jumlahData++;

        System.out.println("----------------------------------------");
        System.out.println(menu.getNamaMenu() + " berhasil ditambahkan.");
        System.out.println("----------------------------------------");
    }

    // Menghitung total pembayaran
    public int hitungTotal() {

        int total = 0;

        for (int i = 0; i < jumlahData; i++) {
            total += daftarMenu[i].getHarga() * jumlahPesanan[i];
        }

        return total;
    }

    // Mencetak struk
    public void cetakStruk() {

        if (jumlahData == 0) {
            System.out.println("\nBelum ada pesanan.");
            return;
        }

        System.out.println("\n======================================================");
        System.out.println("         WARUNG MAKAN SELERA MALAM CAK MUL");
        System.out.println("======================================================");
        System.out.printf("%-4s %-22s %-5s %-10s %-10s%n",
                "No", "Menu", "Qty", "Harga", "Subtotal");
        System.out.println("------------------------------------------------------");

        for (int i = 0; i < jumlahData; i++) {

            int subtotal = daftarMenu[i].getHarga() * jumlahPesanan[i];

            System.out.printf("%-4d %-22s %-5d %-10d %-10d%n",
                    i + 1,
                    daftarMenu[i].getNamaMenu(),
                    jumlahPesanan[i],
                    daftarMenu[i].getHarga(),
                    subtotal);

        }

        System.out.println("------------------------------------------------------");

        int total = hitungTotal();

        System.out.println("Total Bayar : Rp" + total);

        while (true) {

            try {

                System.out.print("Uang Bayar : Rp");
                int bayar = input.nextInt();

                if (bayar < total) {
                    System.out.println("Uang tidak cukup!");
                    continue;
                }

                System.out.println("Kembalian  : Rp" + (bayar - total));
                break;

            } catch (Exception e) {

                System.out.println("Input harus berupa angka!");
                input.nextLine();

            }

        }

        System.out.println("======================================================");
        System.out.println("      Terima Kasih Telah Berkunjung");
        System.out.println("     Warung Makan Selera Malam Cak Mul");
        System.out.println("======================================================");

    }

}