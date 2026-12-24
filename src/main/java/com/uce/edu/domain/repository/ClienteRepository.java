package com.uce.edu.domain.repository;


import com.uce.edu.domain.model.Cliente;

public interface ClienteRepository {
    
    public void create(Cliente cliente);

    public Cliente read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);
    
}
