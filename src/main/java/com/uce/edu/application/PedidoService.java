package com.uce.edu.application;

import com.uce.edu.domain.model.Pedido;
import com.uce.edu.domain.repository.PedidoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository repo;

    public void insertar(Pedido pedido) {
        repo.create(pedido);
        System.out.println("[PedidoService] Se ha insertado correctamente");
    }

    public Pedido buscarPorId(Integer id) {
        System.out.println("[PedidoService] Buscando por id...");
        return repo.read(id);
    }

    public void actualizar(Pedido pedido) {
        repo.update(pedido);
        System.out.println("[PedidoService] Se ha actualizado correctamente");
    }

    public void eliminar(Integer id) {
        repo.delete(id);
        System.out.println("[PedidoService] Se ha eliminado correctamente");
    }
}
