package com.skincare.model;

public class Moisturizer extends ProdukSkincare {

    private String jenisTekstur;
    private String jenisTipeKulit;

    public Moisturizer(String namaProduk, double harga, int stok, String jenisTekstur, String jenisTipeKulit) {
        super(namaProduk, "Moisturizer", harga, stok);
        this.jenisTekstur   = jenisTekstur;
        this.jenisTipeKulit = jenisTipeKulit;
    }

    // GETTER
    public String getJenisTekstur() {
        return jenisTekstur;
    }

    public String getJenisTipeKulit() {
        return jenisTipeKulit;
    }

    // SETTER
    public void setJenisTekstur(String jenisTekstur) {
        if (jenisTekstur == null || jenisTekstur.isBlank()) {
            System.out.println("Jenis tekstur tidak boleh kosong!");
            return;
        }
        this.jenisTekstur = jenisTekstur;
    }

    public void setJenisTipeKulit(String jenisTipeKulit) {
        if (jenisTipeKulit == null || jenisTipeKulit.isBlank()) {
            System.out.println("Jenis tipe kulit tidak boleh kosong!");
            return;
        }
        this.jenisTipeKulit = jenisTipeKulit;
    }

    // METHOD OVERRIDING
    @Override
    public String getDeskripsiKegunaan() {
        return "Pelembab bertekstur " + jenisTekstur
                + " yang cocok untuk kulit " + jenisTipeKulit + ".";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.printf("       -> Tekstur: %s | Tipe Kulit: %s%n", jenisTekstur, jenisTipeKulit);
    }

    public String getDeskripsiKegunaanMoisturizer() {
        return getDeskripsiKegunaan();
    }

    public void tampilkanInfoLengkapMoisturizer() {
        tampilkanInfoLengkap();
        System.out.println("  Tekstur     : " + jenisTekstur);
        System.out.println("  Tipe Kulit  : " + jenisTipeKulit);
    }

    public boolean ringanUntukKulitBerminyak() {
        return jenisTekstur.equalsIgnoreCase("Gel") ||
                jenisTekstur.equalsIgnoreCase("Lotion");
    }
}
