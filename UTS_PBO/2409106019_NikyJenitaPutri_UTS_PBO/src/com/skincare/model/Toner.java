package com.skincare.model;

public class Toner extends ProdukSkincare {

    private String jenisToner;
    private double kandunganPH;

    public Toner(String namaProduk, double harga, int stok, String jenisToner, double kandunganPH) {
        super(namaProduk, "Toner", harga, stok);
        this.jenisToner  = jenisToner;
        this.kandunganPH = kandunganPH;
    }

    // GETTER
    public String getJenisToner() {
        return jenisToner;
    }
    public double getKandunganPH() {
        return kandunganPH;
    }

    // SETTER
    public void setJenisToner(String jenisToner) {
        if (jenisToner == null || jenisToner.isBlank()) {
            System.out.println("Jenis toner tidak boleh kosong!");
            return;
        }
        this.jenisToner = jenisToner;
    }

    public void setKandunganPH(double kandunganPH) {
        if (kandunganPH < 0 || kandunganPH > 14) {
            System.out.println("pH harus antara 0-14!");
            return;
        }
        this.kandunganPH = kandunganPH;
    }

    // METHOD OVERRIDING
    @Override
    public String getDeskripsiKegunaan() {
        return "Toner jenis " + jenisToner + " dengan pH " + kandunganPH
                + " untuk menyeimbangkan dan mempersiapkan kulit sebelum perawatan lanjutan.";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("       -> Jenis: %s | pH: %.1f%n", jenisToner, kandunganPH);
    }

    public String getDeskripsiKegunaanToner() {
        return getDeskripsiKegunaan();
    }

    public void tampilkanInfoLengkapToner() {
        tampilkanInfoLengkap();
        System.out.println("  Jenis Toner : " + jenisToner);
        System.out.printf ("  pH          : %.1f%n", kandunganPH);
    }

    public boolean pHAmanUntukKulit() {
        return kandunganPH >= 4.5 && kandunganPH <= 6.5;
    }

    public boolean adalahExfoliating() {
        return jenisToner.equalsIgnoreCase("Exfoliating");
    }
}
