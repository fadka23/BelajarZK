package com.fif.services.impl;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fif.entity.Logs;

@Repository
public interface DatabaseLogJpaRepositorys
        extends JpaRepository<Logs, Long> {

}