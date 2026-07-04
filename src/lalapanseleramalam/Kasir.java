package lalapanseleramalam;

public class Kasir {

    // Atribut
    private String namaKasir;
    private String namaWarung;

    // Constructor
    public Kasir(String namaKasir, String namaWarung) {
        this.namaKasir = namaKasir;
        this.namaWarung = namaWarung;
    }

    // Getter
    public String getNamaKasir() {
        return namaKasir;
    }

    public String getNamaWarung() {
        return namaWarung;
    }

    // Setter
    public void setNamaKasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public void setNamaWarung(String namaWarung) {
        this.namaWarung = namaWarung;
    }

    // Header Program
    public void tampilHeader() {

        System.out.println("====================================================");
        System.out.println("          " + namaWarung);
        System.out.println("====================================================");
        System.out.println("Kasir : " + namaKasir);
        System.out.println("====================================================");
    }

    // Menu Utama
    public void tampilMenuUtama() {

        System.out.println("\n============== MENU UTAMA ==============");
        System.out.println("1. Menu Lalapan");
        System.out.println("2. Menu Minuman");
        System.out.println("3. Cetak Struk & Bayar");
        System.out.println("4. Keluar");
        System.out.println("========================================");
    }

}