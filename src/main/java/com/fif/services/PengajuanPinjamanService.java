package com.fif.services;

import com.fif.entity.PengajuanPinjamanModel;
import java.util.List;

public interface PengajuanPinjamanService {

    List<PengajuanPinjamanModel> getAllData();

    void save(PengajuanPinjamanModel data);

}