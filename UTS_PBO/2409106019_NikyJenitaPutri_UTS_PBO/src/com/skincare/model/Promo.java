package com.skincare.model;

public class Promo {

    private static int counter = 1;
    private String idPromo;
    private String namaPromo;
    private double diskon;

    public Promo(String namaPromo, double diskon) {
        this.idPromo   = "PR" + counter++;
        this.namaPromo = namaPromo;
        this.diskon    = diskon;
    }

    // GETTER
    public String getIdPromo() {
        return idPromo;
    }
    public String getNamaPromo() {
        return namaPromo;
    }
    public double getDiskon() {
        return diskon;
    }

    // SETTER
    public void setNamaPromo(String namaPromo) {
        if (namaPromo == null || namaPromo.isBlank()) {
            System.out.println("Nama promo tidak boleh kosong!");
            return;
        }
        this.namaPromo = namaPromo;
    }

    public void setDiskon(double diskon) {
        if (diskon < 0 || diskon > 100) {
            System.out.println("Diskon harus antara 0 hingga 100!");
            return;
        }
        this.diskon = diskon;
    }

    public void tampilkanInfo() {
        System.out.printf("%-6s %-20s %-10.0f%%%n", idPromo, namaPromo, diskon);
    }
}
