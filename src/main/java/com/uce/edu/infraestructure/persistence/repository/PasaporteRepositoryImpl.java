package com.uce.edu.infraestructure.persistence.repository;

import java.util.Optional;

import com.uce.edu.domain.model.Pasaporte;
import com.uce.edu.domain.repository.PasaporteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Transactional
public class PasaporteRepositoryImpl implements PasaporteRepository{
     @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pasaporte persona) {
        this.entityManager.persist(persona);
    }

    @Override
    public Pasaporte findById(Integer id) {
        Optional<Pasaporte> p = Optional.ofNullable(this.entityManager.find(Pasaporte.class, id));
        return p.get();
    }

    @Override
    public void deleteById(Integer id) {
        this.entityManager.remove(this.findById(id));
    }

    @Override
    public void update(Pasaporte persona) {
        this.entityManager.merge(persona);
    }

}
