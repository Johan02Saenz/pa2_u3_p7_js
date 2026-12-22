package com.uce.edu.infraestructure.persistence.repository;

import java.util.Optional;

import com.uce.edu.domain.model.Persona;
import com.uce.edu.domain.repository.PersonaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Persona persona) {
        this.entityManager.persist(persona);
    }

    @Override
    public Persona findById(Integer id) {
        Optional<Persona> p = Optional.ofNullable(this.entityManager.find(Persona.class, id));
        return p.isEmpty() ? null : p.get();
    }

    @Override
    public void deleteById(Integer id) {
        this.entityManager.remove(this.findById(id));
    }

    @Override
    public void update(Persona persona) {
        this.entityManager.merge(persona);
    }

}
