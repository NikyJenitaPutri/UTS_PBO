package com.skincare.model;

public class Sunscreen extends ProdukSkincare {

    private int    nilaiSPF;
    private String nilaiPA;

    public Sunscreen(String namaProduk, double harga, int stok, int nilaiSPF, String nilaiPA) {
        super(namaProduk, "Sunscreen", harga, stok);
        this.nilaiSPF = nilaiSPF;
        this.nilaiPA  = nilaiPA;
    }

    // GETTER
    public int getNilaiSPF() {
        return nilaiSPF;
    }
    public String getNilaiPA() {
        return nilaiPA;
    }
    // SETTER
    public void setNilaiSPF(int nilaiSPF) {
        if (nilaiSPF < 15 || nilaiSPF > 100) {
            System.out.println("Nilai SPF harus antara 15-100!");
            return;
        }
        this.nilaiSPF = nilaiSPF;
    }

    public void setNilaiPA(String nilaiPA) {
        if (nilaiPA == null || nilaiPA.isBlank()) {
            System.out.println("Nilai PA tidak boleh kosong!");
            return;
        }
        this.nilaiPA = nilaiPA;
    }

    // METHOD OVERRIDING
    @Override
    public String getDeskripsiKegunaan() {
        return "Perlindungan UV dengan SPF " + nilaiSPF + " " + nilaiPA
                + " untuk melindungi kulit dari paparan sinar matahari.";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("       -> SPF: %d | PA: %s%n", nilaiSPF, nilaiPA);
    }

    public String getDeskripsiKegunaanSunscreen() {
        return getDeskripsiKegunaan();
    }

    public void tampilkanInfoLengkapSunscreen() {
        tampilkanInfoLengkap();
        System.out.println("  SPF         : " + nilaiSPF);
        System.out.println("  PA          : " + nilaiPA);
    }

    public boolean proteksiTinggi() {
        return nilaiSPF >= 50;
    }

    public double jamPerlindungan() {
        return Math.round((nilaiSPF / 3.0) * 10.0) / 10.0;
    }
}
