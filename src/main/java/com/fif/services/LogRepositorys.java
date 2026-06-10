package com.fif.services;

import java.util.List;

import com.fif.entity.Logs;

public interface LogRepositorys {

    List<Logs> queryAll();

    Logs get(Long id);

    Logs save(Logs log);

    void delete(Logs log);

}