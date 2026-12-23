package com.uce.edu.infraestructure.persistence.repository;

import com.uce.edu.domain.model.Archivo;
import com.uce.edu.domain.repository.ArchivoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ArchivoRepositoryImpl implements ArchivoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Archivo archivo) {
        this.entityManager.persist(archivo);
    }

    @Override
    public Archivo read(Integer id) {
        return this.entityManager.find(Archivo.class, id);
    }

    @Override
    public void update(Archivo archivo) {
        this.entityManager.merge(archivo);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(this.read(id));
    }

}
