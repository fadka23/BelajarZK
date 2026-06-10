package com.fif.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fif.entity.Logs;
import com.fif.services.LogRepositorys;

@Component
public class DatabaseLogRepositorys implements LogRepositorys {

    @Autowired
    private DatabaseLogJpaRepositorys databaseLogJpaRepositorys;

    @Override
    public List<Logs> queryAll() {
        return databaseLogJpaRepositorys.findAll();
    }

    @Override
    public Logs get(Long id) {
        return databaseLogJpaRepositorys
                .findById(id)
                .orElse(null);
    }

    @Override
    public Logs save(Logs log) {
        return databaseLogJpaRepositorys.save(log);
    }

    @Override
    public void delete(Logs log) {
        databaseLogJpaRepositorys.delete(log);
    }
}