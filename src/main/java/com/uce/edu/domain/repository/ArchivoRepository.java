package com.uce.edu.domain.repository;

import com.uce.edu.domain.model.Archivo;

public interface ArchivoRepository {

    public void create(Archivo archivo);

    public Archivo read(Integer id);

    public void update(Archivo archivo);

    public void delete(Integer id);
}
