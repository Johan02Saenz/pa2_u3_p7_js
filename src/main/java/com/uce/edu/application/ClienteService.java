package com.uce.edu.application;

import com.uce.edu.domain.model.Cliente;
import com.uce.edu.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository repo;

    public void insertar(Cliente cliente) {
        repo.create(cliente);
        System.out.println("[ClienteService] Se ha insertado correctamente");
    }

    public Cliente buscarPorId(Integer id) {
        System.out.println("[ClienteService] Buscando por id...");
        return repo.read(id);
    }

    public void actualizar(Cliente cliente) {
        repo.update(cliente);
        System.out.println("[ClienteService] Se ha actualizado correctamente");
    }

    public void eliminar(Integer id) {
        repo.delete(id);
        System.out.println("[ClienteService] Se ha eliminado correctamente");
    }

}
