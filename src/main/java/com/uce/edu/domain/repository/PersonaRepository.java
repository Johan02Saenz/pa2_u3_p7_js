package com.uce.edu.domain.repository;

import com.uce.edu.domain.model.Persona;

public interface PersonaRepository {

    public void create(Persona persona);

    public Persona findById(Integer id);

    public void deleteById(Integer id);

    public void update(Persona persona);

}
