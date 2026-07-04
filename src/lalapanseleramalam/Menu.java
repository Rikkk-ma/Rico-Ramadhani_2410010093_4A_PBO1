package lalapanseleramalam;

public class Menu {

    // Atribut (Encapsulation)
    private String kodeMenu;
    private String namaMenu;
    private int harga;

    // Constructor
    public Menu(String kodeMenu, String namaMenu, int harga) {
        this.kodeMenu = kodeMenu;
        this.namaMenu = namaMenu;
        this.harga = harga;
    }

    // Accessor (Getter)
    public String getKodeMenu() {
        return kodeMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public int getHarga() {
        return harga;
    }

    // Mutator (Setter)
    public void setKodeMenu(String kodeMenu) {
        this.kodeMenu = kodeMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Method
    public void tampilInfo() {
        System.out.println(
                kodeMenu + " | " +
                namaMenu + " | Rp" +
                harga);
    }
}