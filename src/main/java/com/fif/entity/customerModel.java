package com.fif.entity;

public class customerModel {

    private Long id;
    private String nama;
    private String telepon;
    private String tujuanPinjaman;

    public customerModel(Long id,
                         String nama,
                         String telepon,
                         String tujuanPinjaman) {

        this.id = id;
        this.nama = nama;
        this.telepon = telepon;
        this.tujuanPinjaman = tujuanPinjaman;
    }

    public Long getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getTujuanPinjaman() {
        return tujuanPinjaman;
    }
}