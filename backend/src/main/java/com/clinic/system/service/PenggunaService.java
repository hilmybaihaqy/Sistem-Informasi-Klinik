package com.clinic.system.service;

import com.clinic.system.model.Pengguna;
import java.util.Optional;

public interface PenggunaService {
    Pengguna registerUser(Pengguna user);

    Optional<Pengguna> findByUsername(String username);

    boolean validateUser(String username, String password);

    java.util.List<Pengguna> findAll();

    Pengguna createUser(Pengguna user);

    void deleteUser(Long id);
}
