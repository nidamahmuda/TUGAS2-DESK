import java.util.Scanner;

public class Main {

    static Menu[] menuRestoran = new Menu[20];
    static int jumlahMenu = 0;

    static String[] pesananNama = new String[50];
    static int[] pesananJumlah = new int[50];
    static int jumlahPesanan = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Isi menu awal minimal 4 makanan dan 4 minuman
        tambahMenuBaru(new Menu("Nasi Goreng", 20000, "Makanan"));
        tambahMenuBaru(new Menu("Ayam Bakar", 30000, "Makanan"));
        tambahMenuBaru(new Menu("Bakso", 15000, "Makanan"));
        tambahMenuBaru(new Menu("Sate Ayam", 25000, "Makanan"));

        tambahMenuBaru(new Menu("Es Teh", 5000, "Minuman"));
        tambahMenuBaru(new Menu("Jus Jeruk", 8000, "Minuman"));
        tambahMenuBaru(new Menu("Kopi Hitam", 7000, "Minuman"));
        tambahMenuBaru(new Menu("Es Jeruk", 6000, "Minuman"));

        int pilih;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Pemesanan");
            System.out.println("2. Manajemen Menu");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt(); sc.nextLine();

            switch (pilih) {
                case 1 -> menuPemesanan();
                case 2 -> menuManajemen();
                case 3 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 3);
    }

    // =====================================================
    //                     PEMESANAN
    // =====================================================
    static void menuPemesanan() {
        jumlahPesanan = 0; // reset pesanan

        while (true) {
            tampilkanMenu();

            System.out.print("Masukkan nama menu (atau ketik 'selesai'): ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("selesai")) break;

            int index = cariMenu(input);

            if (index == -1) {
                System.out.println("Menu tidak ditemukan! Coba lagi.");
                continue;
            }

            System.out.print("Jumlah: ");
            int jml = sc.nextInt(); sc.nextLine();

            pesananNama[jumlahPesanan] = menuRestoran[index].nama;
            pesananJumlah[jumlahPesanan] = jml;
            jumlahPesanan++;

            System.out.println("Pesanan ditambahkan!");
        }

        cetakStruk();
    }

    // Cari menu berdasarkan nama
    static int cariMenu(String nama) {
        for (int i = 0; i < jumlahMenu; i++) {
            if (menuRestoran[i].nama.equalsIgnoreCase(nama))
                return i;
        }
        return -1;
    }

    // =====================================================
    //                     CETAK STRUK
    // =====================================================
    static void cetakStruk() {
        if (jumlahPesanan == 0) {
            System.out.println("Tidak ada pesanan.");
            return;
        }

        int totalBiaya = 0;

        System.out.println("\n===== STRUK PEMBAYARAN =====");
        for (int i = 0; i < jumlahPesanan; i++) {
            int index = cariMenu(pesananNama[i]);
            int harga = menuRestoran[index].harga;
            int subtotal = harga * pesananJumlah[i];

            System.out.println(pesananNama[i] + " x " + pesananJumlah[i] +
                    " = Rp " + subtotal);

            totalBiaya += subtotal;
        }

        System.out.println("-----------------------------");
        System.out.println("Total Biaya: Rp " + totalBiaya);

        // ====== PAJAK ======
        int pajak = (int)(totalBiaya * 0.10);
        System.out.println("Pajak 10%: Rp " + pajak);

        // ====== BIAYA PELAYANAN ======
        int service = 20000;
        System.out.println("Biaya Pelayanan: Rp " + service);

        int totalAkhir = totalBiaya + pajak + service;

        // ====== DISKON 10% > 100.000 ======
        if (totalBiaya > 100000) {
            int diskon = (int)(totalAkhir * 0.10);
            totalAkhir -= diskon;
            System.out.println("Diskon 10%: -Rp " + diskon);
        }

        // ====== BUY 1 GET 1 MINUMAN > 50.000 ======
        boolean adaMinuman = false;
        if (totalBiaya > 50000) {
            for (int i = 0; i < jumlahPesanan; i++) {
                int index = cariMenu(pesananNama[i]);
                if (menuRestoran[index].kategori.equals("Minuman")) {
                    adaMinuman = true;
                    break;
                }
            }

            if (adaMinuman) {
                System.out.println("Promo: Beli 1 Gratis 1 Minuman!");
            }
        }

        System.out.println("-----------------------------");
        System.out.println("Total Bayar: Rp " + totalAkhir);
        System.out.println("=============================\n");
    }

    // =====================================================
    //                 MANAJEMEN MENU
    // =====================================================
    static void menuManajemen() {
        int pilih;
        do {
            System.out.println("\n=== MANAJEMEN MENU ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");
            System.out.print("Pilih: ");
            pilih = sc.nextInt(); sc.nextLine();

            switch (pilih) {
                case 1 -> prosesTambahMenu();
                case 2 -> prosesUbahHarga();
                case 3 -> prosesHapusMenu();
                case 4 -> {}
                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 4);
    }

    // Tambah menu baru
    static void prosesTambahMenu() {
        System.out.print("Nama menu: ");
        String nama = sc.nextLine();

        System.out.print("Harga: ");
        int harga = sc.nextInt(); sc.nextLine();

        System.out.print("Kategori (Makanan/Minuman): ");
        String kategori = sc.nextLine();

        tambahMenuBaru(new Menu(nama, harga, kategori));
        System.out.println("Menu berhasil ditambahkan!");
    }

    // Tambah menu ke array
    static void tambahMenuBaru(Menu m) {
        menuRestoran[jumlahMenu] = m;
        jumlahMenu++;
    }

    // Ubah harga
    static void prosesUbahHarga() {
        tampilkanMenu();
        System.out.print("Pilih nomor menu untuk diubah: ");
        int no = sc.nextInt(); sc.nextLine();

        if (no < 1 || no > jumlahMenu) {
            System.out.println("Nomor tidak valid!");
            return;
        }

        System.out.print("Yakin ingin mengubah harga? (Ya/Tidak): ");
        String konfirmasi = sc.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            System.out.print("Harga baru: ");
            int hargaBaru = sc.nextInt(); sc.nextLine();
            menuRestoran[no - 1].harga = hargaBaru;
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    // Hapus menu
    static void prosesHapusMenu() {
        tampilkanMenu();
        System.out.print("Pilih nomor menu untuk dihapus: ");
        int no = sc.nextInt(); sc.nextLine();

        if (no < 1 || no > jumlahMenu) {
            System.out.println("Nomor tidak valid!");
            return;
        }

        System.out.print("Yakin ingin menghapus? (Ya/Tidak): ");
        String konfirmasi = sc.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {

            for (int i = no - 1; i < jumlahMenu - 1; i++) {
                menuRestoran[i] = menuRestoran[i + 1];
            }
            jumlahMenu--;

            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    // Tampilkan menu berdasarkan kategori
    static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU ===");

        System.out.println("\n--- MAKANAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (menuRestoran[i].kategori.equals("Makanan")) {
                System.out.println((i + 1) + ". " + menuRestoran[i].nama +
                        " - Rp " + menuRestoran[i].harga);
            }
        }

        System.out.println("\n--- MINUMAN ---");
        for (int i = 0; i < jumlahMenu; i++) {
            if (menuRestoran[i].kategori.equals("Minuman")) {
                System.out.println((i + 1) + ". " + menuRestoran[i].nama +
                        " - Rp " + menuRestoran[i].harga);
            }
        }
    }
}
