package com.fif.entity;

public class PengajuanPinjamanModel {

    private String namaLengkap;
    private String nomorTelepon;
    private Long penghasilanBulanan;
    private Long totalCicilanBulanan;
    private String tujuanPinjaman;
    private String riwayatPembayaran;

    public PengajuanPinjamanModel() {
    }

    public PengajuanPinjamanModel(
            String namaLengkap,
            String nomorTelepon,
            Long penghasilanBulanan,
            Long totalCicilanBulanan,
            String tujuanPinjaman,
            String riwayatPembayaran) {

        this.namaLengkap = namaLengkap;
        this.nomorTelepon = nomorTelepon;
        this.penghasilanBulanan = penghasilanBulanan;
        this.totalCicilanBulanan = totalCicilanBulanan;
        this.tujuanPinjaman = tujuanPinjaman;
        this.riwayatPembayaran = riwayatPembayaran;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    public Long getPenghasilanBulanan() {
        return penghasilanBulanan;
    }

    public void setPenghasilanBulanan(Long penghasilanBulanan) {
        this.penghasilanBulanan = penghasilanBulanan;
    }

    public Long getTotalCicilanBulanan() {
        return totalCicilanBulanan;
    }

    public void setTotalCicilanBulanan(Long totalCicilanBulanan) {
        this.totalCicilanBulanan = totalCicilanBulanan;
    }

    public String getTujuanPinjaman() {
        return tujuanPinjaman;
    }

    public void setTujuanPinjaman(String tujuanPinjaman) {
        this.tujuanPinjaman = tujuanPinjaman;
    }

    public String getRiwayatPembayaran() {
        return riwayatPembayaran;
    }

    public void setRiwayatPembayaran(String riwayatPembayaran) {
        this.riwayatPembayaran = riwayatPembayaran;
    }
}