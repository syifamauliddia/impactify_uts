package com.example.impactify2.model;

public class Event {
    private String namaEvent;
    private String lokasi;
    private String tanggal;
    private String harga;
    private String deskripsi;
    private String imageUrl; // Menggunakan URL untuk gambar yang lebih variatif

    public Event(String namaEvent, String lokasi, String tanggal, 
                 String harga, String deskripsi, String imageUrl) {
        this.namaEvent = namaEvent;
        this.lokasi = lokasi;
        this.tanggal = tanggal;
        this.harga = harga;
        this.deskripsi = deskripsi;
        this.imageUrl = imageUrl;
    }

    // Getter
    public String getNamaEvent() { return namaEvent; }
    public String getLokasi() { return lokasi; }
    public String getTanggal() { return tanggal; }
    public String getHarga() { return harga; }
    public String getDeskripsi() { return deskripsi; }
    public String getImageUrl() { return imageUrl; }
}