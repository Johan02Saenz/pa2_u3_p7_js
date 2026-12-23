package com.uce.edu.domain.repository;

import com.uce.edu.domain.model.Hash;

public interface HashRepository {

    public void create(Hash hash);

    public Hash read(Integer id);

    public void update(Hash hash);

    public void delete(Integer id);
}
