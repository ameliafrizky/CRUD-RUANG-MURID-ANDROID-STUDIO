package com.example.pastibisa;

public class Materi {

    private String judul;
    private String deskripsi;
    private String tanggal;

    // constructor kosong, bisa dipake new Materi()
    public Materi() {
        this.judul = "";
        this.deskripsi = "";
        this.tanggal = "";
    }

    // constructor cuma judul
    public Materi(String judul) {
        this.judul = judul;
        this.deskripsi = "";
        this.tanggal = "";
    }

    // constructor full
    public Materi(String judul, String deskripsi, String tanggal) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.tanggal = tanggal;
    }

    // getter
    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getTanggal() {
        return tanggal;
    }

    // setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }
}
