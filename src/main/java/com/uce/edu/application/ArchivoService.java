package com.uce.edu.application;

import com.uce.edu.domain.model.Archivo;
import com.uce.edu.domain.repository.ArchivoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ArchivoService {
    @Inject
    private ArchivoRepository repo;

    public void insertar(Archivo archivo) {
        repo.create(archivo);
        System.out.println("[ArchivoService] Se ha insertado correctamente");
    }

    public Archivo buscarPorId(Integer id) {
        System.out.println("[ArchivoService] Buscando por id...");
        return repo.read(id);
    }

    public void actualizar(Archivo archivo) {
        repo.update(archivo);
        System.out.println("[ArchivoService] Se ha actualizado correctamente");
    }

    public void eliminar(Integer id) {
        repo.delete(id);
        System.out.println("[ArchivoService] Se ha eliminado correctamente");
    }
    
}
