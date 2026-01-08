package com.clinic.system.service.impl;

import com.clinic.system.model.Pengguna;
import com.clinic.system.repository.PenggunaRepository;
import com.clinic.system.service.PenggunaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PenggunaServiceImpl implements PenggunaService {

    private final PenggunaRepository penggunaRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Pengguna registerUser(Pengguna user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return penggunaRepository.save(user);
    }

    @Override
    public Optional<Pengguna> findByUsername(String username) {
        return penggunaRepository.findByUsername(username);
    }

    @Override
    public boolean validateUser(String username, String password) {
        Optional<Pengguna> user = penggunaRepository.findByUsername(username);
        return user.isPresent() && passwordEncoder.matches(password, user.get().getPassword());
    }

    @Override
    public java.util.List<Pengguna> findAll() {
        return penggunaRepository.findAll();
    }

    @Override
    public Pengguna createUser(Pengguna user) {
        if (penggunaRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return penggunaRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        penggunaRepository.deleteById(id);
    }
}
