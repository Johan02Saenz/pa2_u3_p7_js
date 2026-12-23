package com.uce.edu.infraestructure.persistence.repository;

import com.uce.edu.domain.model.Hash;
import com.uce.edu.domain.repository.HashRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class HashRepositoryImpl implements HashRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Hash hash) {
        this.entityManager.persist(hash);
    }

    @Override
    public Hash read(Integer id) {
        return this.entityManager.find(Hash.class, id);
    }

    @Override
    public void update(Hash hash) {
        this.entityManager.merge(hash);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(this.read(id));
    }

}
