package com.fif.services.impl;

import com.fif.entity.PengajuanPinjamanModel;
import com.fif.services.PengajuanPinjamanService;

import java.util.ArrayList;
import java.util.List;

public class PengajuanPinjamanServiceImpl implements PengajuanPinjamanService {

    private static final List<PengajuanPinjamanModel> DATA = new ArrayList<>();

    static {
        DATA.add(new PengajuanPinjamanModel(
                "Budi Santoso",
                "081234567890",
                8000000L,
                1500000L,
                "Modal Usaha",
                "Lancar"));
    }

    @Override
    public List<PengajuanPinjamanModel> getAllData() {
        return DATA;
    }

    @Override
    public void save(PengajuanPinjamanModel data) {
        DATA.add(data);
    }
}