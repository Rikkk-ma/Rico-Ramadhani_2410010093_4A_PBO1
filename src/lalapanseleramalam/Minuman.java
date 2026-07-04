package lalapanseleramalam;

public class Minuman extends Menu {

    // Atribut tambahan
    private String kategori;

    // Constructor
    public Minuman(String kodeMenu, String namaMenu, int harga, String kategori) {
        super(kodeMenu, namaMenu, harga);
        this.kategori = kategori;
    }

    // Getter
    public String getKategori() {
        return kategori;
    }

    // Setter
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Polymorphism (Method Overriding)
    @Override
    public void tampilInfo() {
        System.out.println(
                getKodeMenu() + " | " +
                getNamaMenu() + " | Rp" +
                getHarga() + " | " +
                kategori
        );
    }
}