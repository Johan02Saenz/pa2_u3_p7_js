package com.uce.edu.domain.repository;

import com.uce.edu.domain.model.Pasaporte;

public interface PasaporteRepository {

    public void create(Pasaporte pasaporte);

    public Pasaporte findById(Integer id);

    public void deleteById(Integer id);

    public void update(Pasaporte pasaporte);

}
