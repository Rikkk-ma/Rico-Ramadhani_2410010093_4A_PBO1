package lalapanseleramalam;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Kasir kasir = new Kasir(
                "Rico",
                "WARUNG MAKAN SELERA MALAM CAK MUL");

        Transaksi transaksi = new Transaksi();

        // ================= MENU MAKANAN =================

        Makanan[] makanan = {
            new Makanan("M01","Lalapan Ayam",20000,"Lalapan"),
            new Makanan("M02","Lalapan Bebek",40000,"Lalapan"),
            new Makanan("M03","Lalapan Lele",20000,"Lalapan"),
            new Makanan("M04","Lalapan Nila",30000,"Lalapan"),
            new Makanan("M05","Lalapan Ikan Mas",35000,"Lalapan"),
            new Makanan("M06","Lalapan Bawal",60000,"Lalapan"),
            new Makanan("M07","Lalapan Kakap",70000,"Lalapan"),
            new Makanan("M08","Lalapan Gurame",50000,"Lalapan"),
            new Makanan("M09","Lalapan Bandeng",30000,"Lalapan"),
            new Makanan("M10","Lalapan Cumi",40000,"Lalapan"),
            new Makanan("M11","Lalapan Udang",40000,"Lalapan"),
            new Makanan("M12","Lalapan Kepiting",100000,"Lalapan"),
            new Makanan("M13","Nasi Putih",5000,"Pelengkap")
        };

        // ================= MENU MINUMAN =================

        Minuman[] minuman = {
            new Minuman("MN01","Es Teh",5000,"Minuman"),
            new Minuman("MN02","Teh Hangat",5000,"Minuman"),
            new Minuman("MN03","Es Sirup",5000,"Minuman"),
            new Minuman("MN04","Sirup Hangat",5000,"Minuman"),
            new Minuman("MN05","Es Jeruk",5000,"Minuman"),
            new Minuman("MN06","Jeruk Hangat",5000,"Minuman")
        };

        int pilih;
        int nomor;
        int jumlah;

        do {

            kasir.tampilHeader();
            kasir.tampilMenuUtama();

            try {

                System.out.print("Pilih Menu : ");
                pilih = input.nextInt();

                switch (pilih) {

                    case 1:

                        System.out.println("\n===== MENU LALAPAN =====");

                        for (int i = 0; i < makanan.length; i++) {

                            System.out.println(
                                    (i + 1) + ". "
                                    + makanan[i].getNamaMenu()
                                    + " - Rp"
                                    + makanan[i].getHarga());

                        }

                        System.out.print("Pilih Menu : ");
                        nomor = input.nextInt();

                        System.out.print("Jumlah : ");
                        jumlah = input.nextInt();

                        transaksi.tambahPesanan(
                                makanan[nomor - 1],
                                jumlah);

                        break;

                    case 2:

                        System.out.println("\n===== MENU MINUMAN =====");

                        for (int i = 0; i < minuman.length; i++) {

                            System.out.println(
                                    (i + 1) + ". "
                                    + minuman[i].getNamaMenu()
                                    + " - Rp"
                                    + minuman[i].getHarga());

                        }

                        System.out.print("Pilih Menu : ");
                        nomor = input.nextInt();

                        System.out.print("Jumlah : ");
                        jumlah = input.nextInt();

                        transaksi.tambahPesanan(
                                minuman[nomor - 1],
                                jumlah);

                        break;

                    case 3:

                        transaksi.cetakStruk();

                        break;

                    case 4:

                        System.out.println("Terima kasih telah berkunjung.");

                        break;

                    default:

                        System.out.println("Menu tidak tersedia.");

                }

            } catch (Exception e) {

                System.out.println("Input harus berupa angka!");

                input.nextLine();

                pilih = 0;

            }

        } while (pilih != 4);

    }

}