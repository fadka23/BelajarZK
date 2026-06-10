package com.fif;

import com.fif.entity.PengajuanPinjamanModel;
import com.fif.services.PengajuanPinjamanService;
import com.fif.services.impl.PengajuanPinjamanServiceImpl;

import org.zkoss.bind.annotation.Command;
import org.zkoss.zk.ui.Executions;

public class PengajuanKreditVM {

    private String namaLengkap;
    private String nomorTelepon;
    private Long penghasilanBulanan;
    private Long totalCicilanBulanan;
    private String tujuanPinjaman;
    private String riwayatPembayaran;

    private PengajuanPinjamanService service =
            new PengajuanPinjamanServiceImpl();

    @Command
    public void submit() {

        PengajuanPinjamanModel data =
                new PengajuanPinjamanModel();

        data.setNamaLengkap(namaLengkap);
        data.setNomorTelepon(nomorTelepon);
        data.setPenghasilanBulanan(penghasilanBulanan);
        data.setTotalCicilanBulanan(totalCicilanBulanan);
        data.setTujuanPinjaman(tujuanPinjaman);
        data.setRiwayatPembayaran(riwayatPembayaran);

        service.save(data);

        Executions.sendRedirect(
                "/daftar_pengajuan_pinjaman.zul");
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