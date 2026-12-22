package com.uce.edu.application;

import com.uce.edu.domain.model.Persona;
import com.uce.edu.domain.repository.PersonaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PersonaService {
    @Inject
    private PersonaRepository repo;

    public void insertar (Persona persona){
        this.repo.create(persona);
        System.out.println("[PersonaService] Se ha insertado correctamente");
    }
    public Persona buscarPorId(Integer id){
        return this.repo.findById(id);
    }

}
