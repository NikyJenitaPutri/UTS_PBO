package com.skincare.model;

public class Serum extends ProdukSkincare {

    private String kandunganAktif;
    private double konsentrasi;

    public Serum(String namaProduk, double harga, int stok, String kandunganAktif, double konsentrasi) {
        super(namaProduk, "Serum", harga, stok);
        this.kandunganAktif = kandunganAktif;
        this.konsentrasi    = konsentrasi;
    }

    // GETTER
    public String getKandunganAktif() {
        return kandunganAktif;
    }
    public double getKonsentrasi() {
        return konsentrasi;
    }

    // SETTER
    public void setKandunganAktif(String kandunganAktif) {
        if (kandunganAktif == null || kandunganAktif.isBlank()) {
            System.out.println("Kandungan aktif tidak boleh kosong!");
            return;
        }
        this.kandunganAktif = kandunganAktif;
    }

    public void setKonsentrasi(double konsentrasi) {
        if (konsentrasi <= 0 || konsentrasi > 100) {
            System.out.println("Konsentrasi harus antara 0-100%!");
            return;
        }
        this.konsentrasi = konsentrasi;
    }

    // METHOD OVERRIDING
    @Override
    public String getDeskripsiKegunaan() {
        return "Serum dengan kandungan " + kandunganAktif + " " + konsentrasi
                + "% untuk perawatan intensif kulit.";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("       -> Kandungan: %s (%.1f%%)%n", kandunganAktif, konsentrasi);
    }

    public String getDeskripsiKegunaanSerum() {
        return getDeskripsiKegunaan();
    }

    public void tampilkanInfoLengkapSerum() {
        tampilkanInfoLengkap();

        System.out.println("  Kandungan Aktif : " + kandunganAktif);
        System.out.printf ("  Konsentrasi     : %.1f%%%n", konsentrasi);
    }

    public boolean cocokUntukKulitSensitif() {
        return konsentrasi <= 5.0;
    }
}
