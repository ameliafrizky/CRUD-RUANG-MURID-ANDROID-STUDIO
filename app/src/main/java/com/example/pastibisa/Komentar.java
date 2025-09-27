package com.example.pastibisa;

public class Komentar {
    private int id;
    private String namaSiswa;
    private String komentar;
    private int idMateri;

    public Komentar(int id, String namaSiswa, String komentar) {
        this(id, namaSiswa, komentar, 0);
    }

    public Komentar(int id, String namaSiswa, String komentar, int idMateri) {
        this.id = id;
        this.namaSiswa = namaSiswa;
        this.komentar = komentar;
        this.idMateri = idMateri;
    }

    public int getId() { return id; }
    public String getNamaSiswa() { return namaSiswa; }
    public String getKomentar() { return komentar; }
    public int getIdMateri() { return idMateri; }
}