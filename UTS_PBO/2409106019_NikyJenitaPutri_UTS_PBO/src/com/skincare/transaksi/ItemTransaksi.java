package com.skincare.transaksi;

import com.skincare.model.ProdukSkincare;

class ItemTransaksi {

    protected ProdukSkincare produk;
    protected int jumlah;

    ItemTransaksi(ProdukSkincare produk, int jumlah) {
        this.produk  = produk;
        this.jumlah  = jumlah;
    }

    double getSubtotal() {
        return produk.getHarga() * jumlah;
    }
}
