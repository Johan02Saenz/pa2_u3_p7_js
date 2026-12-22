package com.uce.edu.application;

import com.uce.edu.domain.model.Pasaporte;
import com.uce.edu.domain.repository.PasaporteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PasaporteService {
    @Inject
    private PasaporteRepository repo;

    public void insertar(Pasaporte pasaporte) {
        this.repo.create(pasaporte);
        System.out.println("[PasaporteService] Se ha insertado correctamente");
    }

    public Pasaporte buscarPorId(Integer id) {
        return this.repo.findById(id);
    }
}
