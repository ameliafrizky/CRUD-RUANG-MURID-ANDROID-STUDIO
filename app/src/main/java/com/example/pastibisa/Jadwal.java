package com.example.pastibisa;

public class Jadwal {
    private int id;
    private String nama_kelas, hari, jam;

    public Jadwal() {}

    public Jadwal(int id, String nama_kelas, String hari, String jam){
        this.id = id;
        this.nama_kelas = nama_kelas;
        this.hari = hari;
        this.jam = jam;
    }

    public int getId() { return id; }
    public String getNama_kelas() { return nama_kelas; }
    public String getHari() { return hari; }
    public String getJam() { return jam; }

    public void setId(int id) { this.id = id; }
    public void setNama_kelas(String nama_kelas) { this.nama_kelas = nama_kelas; }
    public void setHari(String hari) { this.hari = hari; }
    public void setJam(String jam) { this.jam = jam; }
}