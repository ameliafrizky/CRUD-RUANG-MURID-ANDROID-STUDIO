package com.example.pastibisa;

public class Diskusi {
    private int id;
    private String nama_siswa, komentar;
    private int id_materi;

    public Diskusi() {}
    public Diskusi(int id, String nama_siswa, String komentar, int id_materi) {
        this.id = id;
        this.nama_siswa = nama_siswa;
        this.komentar = komentar;
        this.id_materi = id_materi;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama_siswa() { return nama_siswa; }
    public void setNama_siswa(String nama_siswa) { this.nama_siswa = nama_siswa; }

    public String getKomentar() { return komentar; }
    public void setKomentar(String komentar) { this.komentar = komentar; }

    public int getId_materi() { return id_materi; }
    public void setId_materi(int id_materi) { this.id_materi = id_materi; }
}