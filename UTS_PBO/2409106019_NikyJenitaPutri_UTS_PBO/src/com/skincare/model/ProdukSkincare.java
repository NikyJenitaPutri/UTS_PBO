package com.skincare.model;

public class ProdukSkincare {

    private static int counter = 1;
    private String idProduk;
    private String namaProduk;
    private String kategori;
    private double harga;
    private int stok;

    public ProdukSkincare(String namaProduk, String kategori, double harga, int stok) {
        this.idProduk   = "P" + counter++;
        this.namaProduk = namaProduk;
        this.kategori   = kategori;
        this.harga      = harga;
        this.stok       = stok;
    }

    // GETTER
    public String getIdProduk() {
        return idProduk;
    }
    public String getNamaProduk() {
        return namaProduk;
    }
    public String getKategori() {
        return kategori;
    }
    public double getHarga() {
        return harga;
    }
    public int getStok() {
        return stok;
    }

    // SETTER
    public void setNamaProduk(String namaProduk) {
        if (namaProduk == null || namaProduk.isBlank()) {
            System.out.println("Nama produk tidak boleh kosong!");
            return;
        }
        this.namaProduk = namaProduk;
    }

    public void setKategori(String kategori) {
        if (kategori == null || kategori.isBlank()) {
            System.out.println("Kategori tidak boleh kosong!");
            return;
        }
        this.kategori = kategori;
    }

    public void setHarga(double harga) {
        if (harga < 0) {
            System.out.println("Harga tidak boleh negatif!");
            return;
        }
        this.harga = harga;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            System.out.println("Stok tidak boleh negatif!");
            return;
        }
        this.stok = stok;
    }

    // METHOD OVERLOADING
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }

    public void kurangiStok(int jumlah, String alasan) {
        this.stok -= jumlah;
        System.out.println("  [Stok berkurang " + jumlah + " karena: " + alasan + "]");
    }

    // METHOD OVERLOADING
    public void tambahStok(int jumlah) {
        this.stok += jumlah;
    }

    public void tambahStok(int jumlah, String alasan) {
        this.stok += jumlah;
        System.out.println("  [Stok bertambah " + jumlah + " karena: " + alasan + "]");
    }

    // METHOD OVERRIDING
    public String getDeskripsiKegunaan() {
        return "Produk skincare umum kategori " + kategori + ".";
    }

    // METHOD OVERRIDING
    public void tampilkanInfo() {
        System.out.printf("%-6s %-22s %-15s %-12.0f %-5d%n",
                idProduk, namaProduk, kategori, harga, stok);
    }

    public void tampilkanInfoLengkap() {
        System.out.println("  ID       : " + idProduk);
        System.out.println("  Nama     : " + namaProduk);
        System.out.println("  Kategori : " + kategori);
        System.out.printf ("  Harga    : Rp %.0f%n", harga);
        System.out.println("  Stok     : " + stok);
    }
}
