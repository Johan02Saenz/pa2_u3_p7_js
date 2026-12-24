package com.uce.edu.domain.repository;

import com.uce.edu.domain.model.Pedido;

public interface PedidoRepository {
    public void create(Pedido pedido);

    public Pedido read(Integer id);

    public void update(Pedido pedido);

    public void delete(Integer id);
}
