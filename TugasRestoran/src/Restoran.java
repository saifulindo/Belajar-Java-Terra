import java.util.Scanner;

/**
 * Kelas Utama Restoran
 * Ini adalah kelas 'Main' yang menjalankan seluruh logika aplikasi.
 * Sesuai instruksi, program ini TIDAK menggunakan struktur pengulangan (loop).
 * Program ini menangani:
 * 1. Menampilkan menu
 * 2. Menerima pesanan (maksimal 4 item)
 * 3. Menghitung total biaya (termasuk pajak, layanan, dan diskon)
 * 4. Mencetak struk pesanan
 */
public class Restoran {

    // --- DATA MENU ---
    // Kita hardcode data menu di sini dalam sebuah array.
    // Minimal 4 menu dari masing-masing kategori (2 makanan, 2 minuman).
    public static Menu[] daftarMenu = new Menu[4];

    // --- DATA PESANAN ---
    // Karena tidak boleh loop dan maks 4 item, kita siapkan 4 "slot" pesanan.
    public static Menu pesanan1 = null;
    public static int qty1 = 0;
    public static Menu pesanan2 = null;
    public static int qty2 = 0;
    public static Menu pesanan3 = null;
    public static int qty3 = 0;
    public static Menu pesanan4 = null;
    public static int qty4 = 0;

    /**
     * Method utama untuk menjalankan program
     */
    public static void main(String[] args) {
        // 1. Inisialisasi data menu
        inisialisasiMenu();

        // 2. Tampilkan menu ke pelanggan
        tampilkanMenu();

        // 3. Proses pemesanan
        prosesPemesanan();

        // 4. Hitung dan cetak struk
        hitungDanCetakStruk();
    }

    /**
     * Mengisi array daftarMenu dengan data menu restoran.
     */
    public static void inisialisasiMenu() {
        daftarMenu[0] = new Menu("Nasi Goreng", 25000, "makanan");
        daftarMenu[1] = new Menu("Mie Ayam", 20000, "makanan");
        daftarMenu[2] = new Menu("Es Teh", 8000, "minuman");
        daftarMenu[3] = new Menu("Jus Jeruk", 12000, "minuman");
    }

    /**
     * Menampilkan daftar menu ke konsol.
     * Tidak menggunakan loop, mengakses array via indeks secara manual.
     */
    public static void tampilkanMenu() {
        System.out.println("--- Selamat Datang di Restoran Sederhana ---");
        System.out.println("--- Daftar Menu ---");

        // Kategori Makanan
        System.out.println("Makanan:");
        System.out.println("  1. " + daftarMenu[0].getNama() + " - Rp" + daftarMenu[0].getHarga());
        System.out.println("  2. " + daftarMenu[1].getNama() + " - Rp" + daftarMenu[1].getHarga());

        // Kategori Minuman
        System.out.println("\nMinuman:");
        System.out.println("  3. " + daftarMenu[2].getNama() + " - Rp" + daftarMenu[2].getHarga());
        System.out.println("  4. " + daftarMenu[3].getNama() + " - Rp" + daftarMenu[3].getHarga());

        System.out.println("-------------------------------------------");
    }

    /**
     * Memproses input pesanan dari pelanggan.
     * Maksimal 4 item, input satu per satu.
     */
    public static void prosesPemesanan() {
        Scanner input = new Scanner(System.in);
        String namaItem;
        int qty;
        String[] parts;

        System.out.println("Silakan masukkan pesanan Anda (maksimal 4 item).");
        System.out.println("Gunakan format: Nama Menu = Jumlah");
        System.out.println("Contoh: Nasi Goreng = 2");
        System.out.println("Ketik 'stop' jika selesai sebelum 4 item.");

        // --- Pesanan 1 ---
        System.out.print("Pesanan 1: ");
        String line1 = input.nextLine();
        if (line1.equalsIgnoreCase("stop")) return; // Selesai lebih awal
        
        parts = line1.split(" = ");
        if (parts.length == 2) {
            namaItem = parts[0];
            qty = Integer.parseInt(parts[1]);
            // Mencari item di menu (pakai if-else)
            if (namaItem.equalsIgnoreCase(daftarMenu[0].getNama())) {
                pesanan1 = daftarMenu[0]; qty1 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[1].getNama())) {
                pesanan1 = daftarMenu[1]; qty1 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[2].getNama())) {
                pesanan1 = daftarMenu[2]; qty1 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[3].getNama())) {
                pesanan1 = daftarMenu[3]; qty1 = qty;
            }
        }

        // --- Pesanan 2 ---
        System.out.print("Pesanan 2: ");
        String line2 = input.nextLine();
        if (line2.equalsIgnoreCase("stop")) return;
        
        parts = line2.split(" = ");
        if (parts.length == 2) {
            namaItem = parts[0];
            qty = Integer.parseInt(parts[1]);
            if (namaItem.equalsIgnoreCase(daftarMenu[0].getNama())) {
                pesanan2 = daftarMenu[0]; qty2 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[1].getNama())) {
                pesanan2 = daftarMenu[1]; qty2 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[2].getNama())) {
                pesanan2 = daftarMenu[2]; qty2 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[3].getNama())) {
                pesanan2 = daftarMenu[3]; qty2 = qty;
            }
        }

        // --- Pesanan 3 ---
        System.out.print("Pesanan 3: ");
        String line3 = input.nextLine();
        if (line3.equalsIgnoreCase("stop")) return;
        
        parts = line3.split(" = ");
        if (parts.length == 2) {
            namaItem = parts[0];
            qty = Integer.parseInt(parts[1]);
            if (namaItem.equalsIgnoreCase(daftarMenu[0].getNama())) {
                pesanan3 = daftarMenu[0]; qty3 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[1].getNama())) {
                pesanan3 = daftarMenu[1]; qty3 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[2].getNama())) {
                pesanan3 = daftarMenu[2]; qty3 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[3].getNama())) {
                pesanan3 = daftarMenu[3]; qty3 = qty;
            }
        }

        // --- Pesanan 4 ---
        System.out.print("Pesanan 4: ");
        String line4 = input.nextLine();
        if (line4.equalsIgnoreCase("stop")) return;
        
        parts = line4.split(" = ");
        if (parts.length == 2) {
            namaItem = parts[0];
            qty = Integer.parseInt(parts[1]);
            if (namaItem.equalsIgnoreCase(daftarMenu[0].getNama())) {
                pesanan4 = daftarMenu[0]; qty4 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[1].getNama())) {
                pesanan4 = daftarMenu[1]; qty4 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[2].getNama())) {
                pesanan4 = daftarMenu[2]; qty4 = qty;
            } else if (namaItem.equalsIgnoreCase(daftarMenu[3].getNama())) {
                pesanan4 = daftarMenu[3]; qty4 = qty;
            }
        }
    }

    /**
     * Menghitung semua biaya dan mencetak struk akhir.
     * Menggunakan struktur keputusan (if) untuk menghitung diskon.
     */
    public static void hitungDanCetakStruk() {
        int subtotal = 0;
        int totalItem1 = 0;
        int totalItem2 = 0;
        int totalItem3 = 0;
        int totalItem4 = 0;

        // Hitung subtotal dari setiap "slot" pesanan
        if (pesanan1 != null) {
            totalItem1 = pesanan1.getHarga() * qty1;
            subtotal += totalItem1;
        }
        if (pesanan2 != null) {
            totalItem2 = pesanan2.getHarga() * qty2;
            subtotal += totalItem2;
        }
        if (pesanan3 != null) {
            totalItem3 = pesanan3.getHarga() * qty3;
            subtotal += totalItem3;
        }
        if (pesanan4 != null) {
            totalItem4 = pesanan4.getHarga() * qty4;
            subtotal += totalItem4;
        }

        // Jika tidak ada pesanan sama sekali
        if (subtotal == 0) {
            System.out.println("Tidak ada pesanan.");
            return;
        }

        // Hitung Pajak dan Biaya Pelayanan
        double pajak = subtotal * 0.10;
        double biayaPelayanan = 20000;
        double totalBiaya = subtotal + pajak + biayaPelayanan;

        // Variabel untuk diskon
        double diskonPersen = 0;
        double potonganMinuman = 0;
        String catatanDiskon = "Tidak ada";
        String catatanPromoMinuman = "Tidak ada";

        // --- Logika Diskon (Struktur Keputusan) ---

        // a. Diskon 10% jika total biaya > 100.000
        if (totalBiaya > 100000) {
            diskonPersen = totalBiaya * 0.10;
            catatanDiskon = "Diskon 10% (Total > 100rb)";
        }

        // b. Promo minuman jika total biaya > 50.000
        if (totalBiaya > 50000) {
            int hargaMinumanTermurah = Integer.MAX_VALUE;
            boolean adaMinuman = false;

            if (pesanan1 != null && pesanan1.getKategori().equals("minuman")) {
                hargaMinumanTermurah = pesanan1.getHarga();
                adaMinuman = true;
            }
            if (pesanan2 != null && pesanan2.getKategori().equals("minuman") && pesanan2.getHarga() < hargaMinumanTermurah) {
                hargaMinumanTermurah = pesanan2.getHarga();
                adaMinuman = true;
            }
            if (pesanan3 != null && pesanan3.getKategori().equals("minuman") && pesanan3.getHarga() < hargaMinumanTermurah) {
                hargaMinumanTermurah = pesanan3.getHarga();
                adaMinuman = true;
            }
            if (pesanan4 != null && pesanan4.getKategori().equals("minuman") && pesanan4.getHarga() < hargaMinumanTermurah) {
                hargaMinumanTermurah = pesanan4.getHarga();
                adaMinuman = true;
            }

            if (adaMinuman) {
                potonganMinuman = hargaMinumanTermurah;
                catatanPromoMinuman = "Promo Minuman (Gratis 1 item minuman termurah)";
            }
        }

        // Hitung total akhir
        double totalAkhir = totalBiaya - diskonPersen - potonganMinuman;

        // --- Cetak Struk ---
        System.out.println("\n\n--- Struk Pembayaran ---");
        System.out.println("Item Dipesan:");
        if (pesanan1 != null) {
            System.out.println(String.format("  - %s (%d x Rp%d) = Rp%d", pesanan1.getNama(), qty1, pesanan1.getHarga(), totalItem1));
        }
        if (pesanan2 != null) {
            System.out.println(String.format("  - %s (%d x Rp%d) = Rp%d", pesanan2.getNama(), qty2, pesanan2.getHarga(), totalItem2));
        }
        if (pesanan3 != null) {
            System.out.println(String.format("  - %s (%d x Rp%d) = Rp%d", pesanan3.getNama(), qty3, pesanan3.getHarga(), totalItem3));
        }
        if (pesanan4 != null) {
            System.out.println(String.format("  - %s (%d x Rp%d) = Rp%d", pesanan4.getNama(), qty4, pesanan4.getHarga(), totalItem4));
        }

        System.out.println("-------------------------------------------");
        System.out.println(String.format("Subtotal Pesanan: \tRp%.0f", (double)subtotal));
        System.out.println(String.format("Pajak Restoran (10%%): \tRp%.0f", pajak));
        System.out.println(String.format("Biaya Pelayanan: \tRp%.0f", biayaPelayanan));
        System.out.println(String.format("Total Biaya Awal: \tRp%.0f", totalBiaya));
        System.out.println("-------------------------------------------");
        System.out.println("Diskon & Promo:");
        System.out.println(String.format("  %s: \t-Rp%.0f", catatanDiskon, diskonPersen));
        System.out.println(String.format("  %s: \t-Rp%.0f", catatanPromoMinuman, potonganMinuman));
        System.out.println("-------------------------------------------");
        System.out.println(String.format("TOTAL AKHIR: \t\tRp%.0f", totalAkhir));
        System.out.println("--- Terima Kasih ---");
    }
}