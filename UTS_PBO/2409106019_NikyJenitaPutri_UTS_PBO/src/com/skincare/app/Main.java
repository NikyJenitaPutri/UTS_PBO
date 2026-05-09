package com.skincare.app;

import com.skincare.model.*;
import com.skincare.transaksi.Transaksi;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);
    private static ArrayList<ProdukSkincare>daftarProduk = new ArrayList<>();
    private static ArrayList<Promo>daftarPromo = new ArrayList<>();
    private static ArrayList<Transaksi>daftarTransaksi = new ArrayList<>();

    public static void main(String[] args) {
        int menu;
        do {
            System.out.println("\n====================================");
            System.out.println("      SISTEM PENJUALAN SKINCARE");
            System.out.println("====================================");
            System.out.println("1. Kelola Produk");
            System.out.println("2. Kelola Promo");
            System.out.println("3. Kelola Transaksi");
            System.out.println("0. Keluar");
            System.out.println("====================================");
            System.out.print("Pilih Menu : ");

            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    menuProduk();
                    break;
                case 2:
                    menuPromo();
                    break;
                case 3:
                    menuTransaksi();
                    break;
                case 0:
                    System.out.println("Terima kasih menggunakan program!"); break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        } while (menu != 0);
    }

    static void menuProduk() {
        int pilih;
        do {
            System.out.println("\n========== MENU PRODUK ==========");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Lihat Semua Produk");
            System.out.println("3. Lihat Detail Produk");
            System.out.println("4. Edit Produk");
            System.out.println("5. Hapus Produk");
            System.out.println("0. Kembali");
            System.out.println("=================================");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    menuTambahProduk();
                    break;
                case 2:
                    tampilkanProduk();
                    break;
                case 3:
                    lihatDetailProduk();
                    break;
                case 4:
                    menuEditProduk();
                    break;
                case 5:
                    hapusProduk();
                    break;
            }
        } while (pilih != 0);
    }

    static void menuTambahProduk() {
        System.out.println("\n=== TAMBAH PRODUK ===");
        System.out.println("Pilih Jenis Produk:");
        System.out.println("1. Serum");
        System.out.println("2. Moisturizer");
        System.out.println("3. Sunscreen");
        System.out.println("4. Toner");
        System.out.println("0. Batal");
        System.out.print("Pilih : ");

        int jenis = input.nextInt();
        input.nextLine();

        switch (jenis) {
            case 1:
                tambahSerum();
                break;
            case 2:
                tambahMoisturizer();
                break;
            case 3:
                tambahSunscreen();
                break;
            case 4:
                tambahToner();
                break;
            case 0:
                return;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }

    static String inputNama() {
        System.out.print("Nama Produk : ");
        return input.nextLine();
    }
    static double inputHarga() {
        System.out.print("Harga       : ");
        double h = input.nextDouble();
        input.nextLine();
        return h;
    }
    static int inputStok() {
        System.out.print("Stok        : ");
        int s = input.nextInt();
        input.nextLine();
        return s;
    }
    static void tambahSerum() {
        System.out.println("\n--- Tambah Serum ---");
        String nama  = inputNama();
        double harga = inputHarga();
        int stok  = inputStok();

        System.out.print("Kandungan Aktif (cth: Niacinamide, Vitamin C) : ");
        String kandungan = input.nextLine();

        System.out.print("Konsentrasi (%) : ");
        double konsentrasi = input.nextDouble();
        input.nextLine();

        Serum serum = new Serum(nama, harga, stok, kandungan, konsentrasi);
        daftarProduk.add(serum);

        System.out.println("Serum berhasil ditambahkan!");
        if (serum.cocokUntukKulitSensitif()) {
            System.out.println("Info: Produk ini cocok untuk kulit sensitif (konsentrasi <= 5%).");
        }
    }

    static void tambahMoisturizer() {
        System.out.println("\n--- Tambah Moisturizer ---");
        String nama  = inputNama();
        double harga = inputHarga();
        int stok  = inputStok();

        System.out.print("Jenis Tekstur (Gel/Cream/Lotion/Balm) : ");
        String tekstur = input.nextLine();

        System.out.print("Cocok untuk Tipe Kulit (Berminyak/Kering/Normal/Kombinasi) : ");
        String tipeKulit = input.nextLine();

        Moisturizer moist = new Moisturizer(nama, harga, stok, tekstur, tipeKulit);
        daftarProduk.add(moist);

        System.out.println("Moisturizer berhasil ditambahkan!");
        if (moist.ringanUntukKulitBerminyak()) {
            System.out.println("Info: Tekstur ini ringan dan cocok untuk kulit berminyak.");
        }
    }

    static void tambahSunscreen() {
        System.out.println("\n--- Tambah Sunscreen ---");
        String nama  = inputNama();
        double harga = inputHarga();
        int    stok  = inputStok();

        System.out.print("Nilai SPF (misal: 30, 50) : ");
        int nilaiSPF = input.nextInt();
        input.nextLine();

        System.out.print("Nilai PA (misal: PA++, PA+++) : ");
        String nilaiPA = input.nextLine();

        Sunscreen sc = new Sunscreen(nama, harga, stok, nilaiSPF, nilaiPA);
        daftarProduk.add(sc);

        System.out.println("Sunscreen berhasil ditambahkan!");
        System.out.printf("Info: Estimasi jam perlindungan = %.1f jam.%n", sc.jamPerlindungan());
        if (sc.proteksiTinggi()) {
            System.out.println("Info: Produk ini memiliki proteksi tinggi (SPF >= 50).");
        }
    }

    static void tambahToner() {
        System.out.println("\n--- Tambah Toner ---");
        String nama  = inputNama();
        double harga = inputHarga();
        int    stok  = inputStok();

        System.out.print("Jenis Toner (Hydrating/Exfoliating/Balancing/Brightening) : ");
        String jenisToner = input.nextLine();

        System.out.print("Kandungan pH (cth: 5.5) : ");
        double ph = input.nextDouble();
        input.nextLine();

        Toner toner = new Toner(nama, harga, stok, jenisToner, ph);
        daftarProduk.add(toner);

        System.out.println("Toner berhasil ditambahkan!");
        if (toner.pHAmanUntukKulit()) {
            System.out.println("Info: pH produk ini aman untuk kulit wajah (4.5 - 6.5).");
        } else {
            System.out.println("Peringatan: pH di luar rentang ideal kulit (4.5 - 6.5).");
        }
    }

    static void tampilkanProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }
        System.out.println("\n-----------------------------------------------------------------------");
        System.out.printf("%-6s %-22s %-15s %-12s %-5s%n",
                "ID", "Nama Produk", "Kategori", "Harga", "Stok");
        System.out.println("-----------------------------------------------------------------------");
        for (ProdukSkincare p : daftarProduk) {
            p.tampilkanInfo();
        }
        System.out.println("-----------------------------------------------------------------------");
    }

    static void tampilkanProduk(String kategori) {
        boolean ada = false;
        System.out.println("\n=== Produk Kategori: " + kategori + " ===");
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-6s %-22s %-15s %-12s %-5s%n",
                "ID", "Nama Produk", "Kategori", "Harga", "Stok");
        System.out.println("-----------------------------------------------------------------------");
        for (ProdukSkincare p : daftarProduk) {
            if (p.getKategori().equalsIgnoreCase(kategori)) {
                p.tampilkanInfo();
                ada = true;
            }
        }
        System.out.println("-----------------------------------------------------------------------");
        if (!ada) System.out.println("Tidak ada produk dalam kategori " + kategori + ".");
    }

    static void lihatDetailProduk() {
        tampilkanProduk();
        if (daftarProduk.isEmpty()) return;

        System.out.print("\nMasukkan ID Produk : ");
        String id = input.nextLine();
        ProdukSkincare p = cariProduk(id);

        System.out.println("\n========================================");
        System.out.println("           DETAIL PRODUK SKINCARE       ");
        System.out.println("========================================");

        if (p != null) {
            System.out.println("ID Produk   : " + id);
            System.out.println("Nama Produk : " + p.getNamaProduk());
            System.out.println("Kategori    : " + p.getKategori());
            System.out.println("----------------------------------------");

            String kategori = p.getKategori();

            switch (kategori.toLowerCase()) {
                case "serum":
                    ((Serum) p).tampilkanInfoLengkapSerum();
                    break;
                case "moisturizer":
                    ((Moisturizer) p).tampilkanInfoLengkapMoisturizer();
                    break;
                case "sunscreen":
                    ((Sunscreen) p).tampilkanInfoLengkapSunscreen();
                    break;
                case "toner":
                    ((Toner) p).tampilkanInfoLengkapToner();
                    break;
                default:
                    System.out.println("Detail kategori tidak tersedia!");
            }

            System.out.println("\n----------- DESKRIPSI -----------");
            System.out.println(p.getDeskripsiKegunaan());

        } else {
            System.out.println("\n⚠ Produk tidak ditemukan!");
        }

        System.out.println("========================================\n");
    }

    static ProdukSkincare cariProduk(String idProduk) {
        for (ProdukSkincare p : daftarProduk)
            if (p.getIdProduk().equalsIgnoreCase(idProduk)) return p;
        return null;
    }

    static void editProduk(ProdukSkincare produk) {
        System.out.println("Data yang bisa diedit: Nama, Harga, Stok");
        System.out.print("Nama Baru  : ");
        produk.setNamaProduk(input.nextLine());
        System.out.print("Harga Baru : ");
        produk.setHarga(input.nextDouble());
        System.out.print("Stok Baru  : ");
        produk.setStok(input.nextInt());
        input.nextLine();
        System.out.println("Produk berhasil diupdate!");
    }

    static void menuEditProduk() {
        tampilkanProduk();
        if (daftarProduk.isEmpty()) return;

        System.out.print("Masukkan ID Produk : ");
        String idProduk = input.nextLine();
        ProdukSkincare produk = cariProduk(idProduk);

        if (produk == null) {
            System.out.println("Produk tidak ditemukan!");
            return;
        }

        editProduk(produk);
    }

    static void hapusProduk() {
        tampilkanProduk();
        if (daftarProduk.isEmpty()) return;

        System.out.print("Masukkan ID Produk : ");
        String idProduk = input.nextLine();
        ProdukSkincare produk = cariProduk(idProduk);

        if (produk != null) {
            daftarProduk.remove(produk);
            System.out.println("Produk berhasil dihapus!");
        } else {
            System.out.println("Produk tidak ditemukan!");
        }
    }

    static void menuPromo() {
        int pilih;
        do {
            System.out.println("\n========== MENU PROMO ==========");
            System.out.println("1. Tambah Promo");
            System.out.println("2. Lihat Promo");
            System.out.println("3. Edit Promo");
            System.out.println("4. Hapus Promo");
            System.out.println("0. Kembali");
            System.out.println("================================");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama Promo : ");
                    String namaPromo = input.nextLine();
                    System.out.print("Diskon (%) : ");
                    double diskon = input.nextDouble();
                    input.nextLine();
                    daftarPromo.add(new Promo(namaPromo, diskon));
                    System.out.println("Promo berhasil ditambahkan!");
                    break;
                case 2:
                    tampilkanPromo();
                    break;
                case 3:
                    editPromo();
                    break;
                case 4:
                    hapusPromo();
                    break;
            }
        } while (pilih != 0);
    }

    static void tampilkanPromo() {
        if (daftarPromo.isEmpty()) { System.out.println("Belum ada promo."); return; }
        System.out.println("\n-----------------------------------------");
        System.out.printf("%-6s %-22s %-10s%n", "ID", "Nama Promo", "Diskon");
        System.out.println("-----------------------------------------");
        for (Promo p : daftarPromo) p.tampilkanInfo();
        System.out.println("-----------------------------------------");
    }

    static Promo cariPromo(String idPromo) {
        for (Promo p : daftarPromo)
            if (p.getIdPromo().equalsIgnoreCase(idPromo)) return p;
        return null;
    }

    static void editPromo() {
        tampilkanPromo();
        if (daftarPromo.isEmpty()) return;
        System.out.print("Masukkan ID Promo : ");
        Promo promo = cariPromo(input.nextLine());
        if (promo != null) {
            System.out.print("Nama Promo Baru : ");
            promo.setNamaPromo(input.nextLine());
            System.out.print("Diskon Baru     : ");
            promo.setDiskon(input.nextDouble());
            input.nextLine();
            System.out.println("Promo berhasil diupdate!");
        } else {
            System.out.println("Promo tidak ditemukan!");
        }
    }

    static void hapusPromo() {
        tampilkanPromo();
        if (daftarPromo.isEmpty()) return;
        System.out.print("Masukkan ID Promo : ");
        Promo promo = cariPromo(input.nextLine());
        if (promo != null) {
            daftarPromo.remove(promo);
            System.out.println("Promo berhasil dihapus!");
        } else {
            System.out.println("Promo tidak ditemukan!");
        }
    }

    static void menuTransaksi() {
        int pilih;
        do {
            System.out.println("\n========== MENU TRANSAKSI ==========");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Lihat Transaksi");
            System.out.println("3. Edit Transaksi");
            System.out.println("4. Hapus Transaksi");
            System.out.println("0. Kembali");
            System.out.println("====================================");
            System.out.print("Pilih : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    buatTransaksi();
                    break;
                case 2:
                    lihatTransaksi();
                    break;
                case 3:
                    editTransaksi();
                    break;
                case 4:
                    hapusTransaksi();
                    break;
            }
        } while (pilih != 0);
    }

    static void buatTransaksi() {
        if (daftarProduk.isEmpty()) { System.out.println("Produk belum ada!"); return; }

        ArrayList<ProdukSkincare>daftarProdukDibeli = new ArrayList<>();
        ArrayList<Integer>daftarJumlahProduk = new ArrayList<>();

        boolean tambah = true;
        while (tambah) {
            tampilkanProduk();
            System.out.print("Masukkan ID Produk : ");
            String idProduk = input.nextLine();
            ProdukSkincare produk = cariProduk(idProduk);

            if (produk == null) {
                System.out.println("Produk tidak ditemukan!");
                continue;
            }
            if (produk.getStok() == 0) {
                System.out.println("Stok produk habis!");
                continue;
            }

            System.out.print("Jumlah : ");
            int jumlah = input.nextInt(); input.nextLine();

            if (jumlah > produk.getStok()) {
                System.out.println("Stok tidak mencukupi! Stok: " + produk.getStok());
                continue;
            }

            daftarProdukDibeli.add(produk);
            daftarJumlahProduk.add(jumlah);
            produk.kurangiStok(jumlah);

            System.out.print("Tambah produk lagi? (y/n) : ");
            tambah = input.nextLine().equalsIgnoreCase("y");
        }

        Promo promoDipilih = null;
        if (!daftarPromo.isEmpty()) {
            System.out.print("Gunakan promo? (y/n) : ");
            if (input.nextLine().equalsIgnoreCase("y")) {
                tampilkanPromo();
                System.out.print("Masukkan ID Promo : ");
                promoDipilih = cariPromo(input.nextLine());
            }
        }

        Transaksi transaksiBaru = new Transaksi(daftarProdukDibeli, daftarJumlahProduk, promoDipilih);
        daftarTransaksi.add(transaksiBaru);
        System.out.println("Transaksi berhasil dibuat!");

        System.out.print("Masukkan nama kasir (kosongkan jika tidak perlu) : ");
        String kasir = input.nextLine();
        if (kasir.isBlank()) {
            transaksiBaru.tampilkanStruk();
        } else {
            transaksiBaru.tampilkanStruk(kasir);
        }
    }

    static void lihatTransaksi() {
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        for (Transaksi t : daftarTransaksi) t.tampilkanStruk();
    }

    static void editTransaksi() {
        lihatTransaksi();
        if (daftarTransaksi.isEmpty()) return;

        System.out.print("Masukkan ID Transaksi : ");
        String idTransaksi = input.nextLine();

        for (Transaksi transaksi : daftarTransaksi) {
            if (!transaksi.getIdTransaksi().equalsIgnoreCase(idTransaksi)) continue;

            int menuEdit;
            do {
                System.out.println("\n======= EDIT TRANSAKSI =======");
                System.out.println("1. Tambah Produk");
                System.out.println("2. Edit Jumlah Produk");
                System.out.println("3. Hapus Produk");
                System.out.println("4. Ganti Promo");
                System.out.println("5. Simulasi Total dengan Promo Lain");
                System.out.println("0. Selesai");
                System.out.print("Pilih : ");

                menuEdit = input.nextInt(); input.nextLine();

                switch (menuEdit) {
                    case 1:
                        tampilkanProduk();
                        System.out.print("ID Produk : ");
                        ProdukSkincare produk = cariProduk(input.nextLine());
                        if (produk == null) {
                            System.out.println("Tidak ditemukan!");
                            break;
                        }
                        if (produk.getStok() == 0) {
                            System.out.println("Stok habis!");
                            break;
                        }
                        System.out.print("Jumlah : ");
                        int jml = input.nextInt();
                        input.nextLine();
                        if (jml > produk.getStok()) {
                            System.out.println("Stok tidak cukup!");
                            break;
                        }
                        System.out.print("Catatan tambahan (kosongkan jika tidak ada) : ");
                        String catatan = input.nextLine();
                        if (catatan.isBlank()) {
                            transaksi.tambahProduk(produk, jml);
                        } else {
                            transaksi.tambahProduk(produk, jml, catatan);
                        }
                        break;

                    case 2:
                        transaksi.tampilkanDetailProduk();
                        System.out.print("Nomor produk : ");
                        int idx = input.nextInt() - 1;
                        input.nextLine();
                        if (idx < 0 || idx >= transaksi.getJumlahItem()) {
                            System.out.println("Tidak valid!");
                            break;
                        }
                        System.out.print("Jumlah baru : ");
                        int jmlBaru = input.nextInt();
                        input.nextLine();
                        transaksi.editJumlahProduk(idx, jmlBaru);
                        break;

                    case 3:
                        transaksi.tampilkanDetailProduk();
                        System.out.print("Nomor produk : ");
                        int idxHapus = input.nextInt() - 1;
                        input.nextLine();
                        transaksi.hapusProduk(idxHapus);
                        break;

                    case 4:
                        tampilkanPromo();
                        System.out.print("ID Promo : ");
                        Promo pBaru = cariPromo(input.nextLine());
                        if (pBaru == null) {
                            System.out.println("Promo tidak ditemukan!");
                        }
                        else {
                            transaksi.setPromo(pBaru);
                            System.out.println("Promo diganti: " + pBaru.getNamaPromo());
                        }
                        break;

                    case 5:
                        tampilkanPromo();
                        if (daftarPromo.isEmpty()) {
                            System.out.println("Belum ada promo.");
                            break;
                        }
                        System.out.print("ID Promo untuk simulasi : ");
                        Promo pSim = cariPromo(input.nextLine());
                        if (pSim == null) {
                            System.out.println("Promo tidak ditemukan!");
                            break;
                        }
                        double totalSim = transaksi.hitungTotal(pSim);
                        System.out.printf("Simulasi total dengan promo '%s' (%.0f%%): Rp %.0f%n",
                                pSim.getNamaPromo(), pSim.getDiskon(), totalSim);
                        break;
                }
            } while (menuEdit != 0);
            return;
        }
        System.out.println("Transaksi tidak ditemukan!");
    }

    static void hapusTransaksi() {
        lihatTransaksi();
        if (daftarTransaksi.isEmpty()) return;

        System.out.print("Masukkan ID Transaksi : ");
        String idTransaksi = input.nextLine();

        for (int i = 0; i < daftarTransaksi.size(); i++) {
            if (daftarTransaksi.get(i).getIdTransaksi().equalsIgnoreCase(idTransaksi)) {
                daftarTransaksi.get(i).kembalikanStok();
                daftarTransaksi.remove(i);
                System.out.println("Transaksi berhasil dihapus!");
                return;
            }
        }
        System.out.println("Transaksi tidak ditemukan!");
    }
}