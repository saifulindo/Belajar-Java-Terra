/**
 * Kelas Menu
 * Ini adalah kelas sederhana (POJO - Plain Old Java Object) untuk merepresentasikan
 * satu item menu di restoran.
 * Kelas ini berisi atribut dasar: nama, harga, dan kategori.
 */
public class Menu {
    String nama;
    int harga;
    String kategori; // "makanan" atau "minuman"

    /**
     * Constructor untuk membuat objek Menu baru.
     * @param nama Nama dari menu (misal: "Nasi Goreng")
     * @param harga Harga satuan menu (misal: 15000)
     * @param kategori Kategori menu ("makanan" atau "minuman")
     */
    public Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter methods
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }
}
