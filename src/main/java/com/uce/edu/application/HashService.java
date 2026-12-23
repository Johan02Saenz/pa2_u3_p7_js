package com.uce.edu.application;

import com.uce.edu.domain.model.Hash;
import com.uce.edu.domain.repository.HashRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class HashService {
    @Inject
    private HashRepository repo;

    public void insertar(Hash hash) {
        repo.create(hash);
        System.out.println("[HashService] Se ha insertado correctamente");
    }

    public Hash buscarPorId(Integer id) {
        System.out.println("[HashService] Buscando por id...");
        return repo.read(id);
    }

    public void actualizar(Hash hash) {
        repo.update(hash);
        System.out.println("[HashService] Se ha actualizado correctamente");
    }

    public void eliminar(Integer id) {
        repo.delete(id);
        System.out.println("[HashService] Se ha eliminado correctamente");
    }

}
