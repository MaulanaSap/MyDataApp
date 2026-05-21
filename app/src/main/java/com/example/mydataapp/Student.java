package com.example.mydataapp;
public class Student {
    private String nim;
    private String name;
    private String prodi;
    private String kelas;
    private String alamat;
    private String email;

    public Student(String nim, String name, String prodi, String kelas, String alamat, String email) {
        this.nim = nim;
        this.name = name;
        this.prodi = prodi;
        this.kelas = kelas;
        this.alamat = alamat;
        this.email = email;
    }

    // Getter untuk mengambil data di Adapter
    public String getNim() { return nim; }
    public String getName() { return name; }
    public String getProdi() { return prodi; }
    public String getKelas() { return kelas; }
    public String getAlamat() { return alamat; }
    public String getEmail() { return email; }
}