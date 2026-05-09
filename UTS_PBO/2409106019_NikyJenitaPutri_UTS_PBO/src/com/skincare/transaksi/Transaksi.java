package com.skincare.transaksi;

import com.skincare.model.ProdukSkincare;
import com.skincare.model.Promo;
import java.util.ArrayList;

public class Transaksi {

    private static int counter = 1;
    private String idTransaksi;
    private ArrayList<ItemTransaksi> daftarItem;
    private Promo promo;

    public Transaksi(ArrayList<ProdukSkincare> daftarProduk, ArrayList<Integer> daftarJumlah, Promo promo) {
        this.idTransaksi = "T" + counter++;
        this.daftarItem  = new ArrayList<>();
        for (int i = 0; i < daftarProduk.size(); i++) {
            this.daftarItem.add(new ItemTransaksi(daftarProduk.get(i), daftarJumlah.get(i)));
        }
        this.promo = promo;
    }

    // GETTER
    public String getIdTransaksi() {
        return idTransaksi;
    }
    public Promo getPromo() {
        return promo;
    }
    public int getJumlahItem() {
        return daftarItem.size();
    }
    public ProdukSkincare getProdukDiItem(int index) {
        return daftarItem.get(index).produk;
    }
    public int getJumlahDiItem(int index) {
        return daftarItem.get(index).jumlah;
    }
    public int getStokTersedia(int index) {
        ItemTransaksi item = daftarItem.get(index);
        return item.produk.getStok() + item.jumlah;
    }

    // SETTER
    public void setPromo(Promo promo) {
        this.promo = promo;
    }

    // METHOD OVERLOADING
    public void tambahProduk(ProdukSkincare p, int jumlah) {
        daftarItem.add(new ItemTransaksi(p, jumlah));
        p.kurangiStok(jumlah, "ditambahkan ke transaksi " + idTransaksi);
    }

    public void tambahProduk(ProdukSkincare p, int jumlah, String catatan) {
        daftarItem.add(new ItemTransaksi(p, jumlah));
        p.kurangiStok(jumlah, "ditambahkan ke transaksi " + idTransaksi);
        System.out.println("  [Catatan] " + catatan);
    }

    public void editJumlahProduk(int index, int jumlahBaru) {
        if (index < 0 || index >= daftarItem.size()) {
            System.out.println("Index produk tidak valid!");
            return;
        }
        ItemTransaksi item = daftarItem.get(index);
        int jumlahLama = item.jumlah;
        item.produk.tambahStok(jumlahLama, "rollback edit transaksi " + idTransaksi);

        if (jumlahBaru > item.produk.getStok()) {
            System.out.println("Stok tidak mencukupi!");
            item.produk.kurangiStok(jumlahLama);
            return;
        }

        item.produk.kurangiStok(jumlahBaru, "edit jumlah transaksi " + idTransaksi);
        item.jumlah = jumlahBaru;
        System.out.println("Jumlah produk berhasil diubah.");
    }

    public void hapusProduk(int index) {
        if (index < 0 || index >= daftarItem.size()) return;
        ItemTransaksi item = daftarItem.get(index);
        item.produk.tambahStok(item.jumlah, "produk dihapus dari transaksi " + idTransaksi);
        daftarItem.remove(index);
    }

    public void tampilkanDetailProduk() {
        if (daftarItem.isEmpty()) {
            System.out.println("Belum ada produk dalam transaksi.");
            return;
        }
        for (int i = 0; i < daftarItem.size(); i++) {
            ItemTransaksi item = daftarItem.get(i);
            System.out.println((i + 1) + ". "
                    + item.produk.getNamaProduk()
                    + " | Jumlah : " + item.jumlah);
        }
    }

    // METHOD OVERLOADING
    public void tampilkanStruk() {
        double total = hitungTotal();
        cetakStruk(total, null);
    }

    public void tampilkanStruk(String namaKasir) {
        double total = hitungTotal();
        cetakStruk(total, namaKasir);
    }

    // METHOD OVERLOADING
    public double hitungTotal() {
        double total = 0;
        for (ItemTransaksi item : daftarItem) {
            total += item.getSubtotal();
        }
        if (promo != null) {
            total -= total * promo.getDiskon() / 100;
        }
        return total;
    }

    public double hitungTotal(Promo promoSimulasi) {
        double total = 0;
        for (ItemTransaksi item : daftarItem) {
            total += item.getSubtotal();
        }
        if (promoSimulasi != null) {
            total -= total * promoSimulasi.getDiskon() / 100;
        }
        return total;
    }

    private void cetakStruk(double total, String namaKasir) {
        double subtotalKeseluruhan = 0;
        for (ItemTransaksi item : daftarItem) {
            subtotalKeseluruhan += item.getSubtotal();
        }

        System.out.println("\n================================================");
        System.out.println("              STRUK TRANSAKSI");
        System.out.println("ID Transaksi : " + idTransaksi);
        if (namaKasir != null && !namaKasir.isBlank()) {
            System.out.println("Kasir        : " + namaKasir);
        }
        System.out.println("================================================");
        System.out.printf("%-20s %-6s %-10s %-10s%n",
                "Produk", "Qty", "Harga", "Subtotal");
        System.out.println("------------------------------------------------");

        for (ItemTransaksi item : daftarItem) {
            double subtotal = item.getSubtotal();
            System.out.printf("%-20s %-6d %-10.0f %-10.0f%n",
                    item.produk.getNamaProduk(),
                    item.jumlah,
                    item.produk.getHarga(),
                    subtotal);
        }

        System.out.println("------------------------------------------------");
        System.out.printf("Subtotal     : Rp %.0f%n", subtotalKeseluruhan);

        if (promo != null) {
            double diskon = subtotalKeseluruhan * promo.getDiskon() / 100;
            System.out.printf("Promo (%s)  : -Rp %.0f (%.0f%%)%n",
                    promo.getNamaPromo(), diskon, promo.getDiskon());
        }

        System.out.println("------------------------------------------------");
        System.out.printf("TOTAL BAYAR  : Rp %.0f%n", total);
        System.out.println("================================================");
    }

    public void kembalikanStok() {
        for (ItemTransaksi item : daftarItem) {
            item.produk.tambahStok(item.jumlah, "transaksi " + idTransaksi + " dihapus");
        }
    }
}