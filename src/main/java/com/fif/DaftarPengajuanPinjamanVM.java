package com.fif;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.zkoss.bind.annotation.BindingParam;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zul.Messagebox;

import com.fif.entity.PengajuanPinjamanModel;
import com.fif.services.PengajuanPinjamanService;
import com.fif.services.impl.PengajuanPinjamanServiceImpl;

public class DaftarPengajuanPinjamanVM {

    private String keyword;

    private List<PengajuanPinjamanModel> listPengajuan;

    private PengajuanPinjamanService service =
            new PengajuanPinjamanServiceImpl();

    @Init
    public void init() {
        refreshData();
    }

    private void refreshData() {
        listPengajuan = service.getAllData();
    }

    @Command
    @NotifyChange("listPengajuan")
    public void cari() {
        if (keyword == null || keyword.trim().isEmpty()) {
            listPengajuan = service.getAllData();
            return;
        }

        listPengajuan = service.getAllData().stream()
                .filter(data ->
                        data.getNamaLengkap()
                                .toLowerCase()
                                .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public List<PengajuanPinjamanModel> getListPengajuan() {
        return listPengajuan;
    }

    @Command
    public void updateData(
            @BindingParam("data") PengajuanPinjamanModel data) {

        if (data == null) {
            Messagebox.show("Data tidak ditemukan!");
            return;
        }

        Messagebox.show("Update : " + data.getNamaLengkap());
    }

    @Command
    public void deleteData(
            @BindingParam("data") PengajuanPinjamanModel data) {

        if (data == null) {
            Messagebox.show("Data tidak ditemukan!");
            return;
        }

        Messagebox.show("Delete : " + data.getNamaLengkap());
    }
}