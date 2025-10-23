package com.carstore.carstore.service;

import com.carstore.carstore.entity.Carro;
import com.carstore.carstore.repository.CarroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private final CarroRepository repo;
    public CarroService(CarroRepository repo) { this.repo = repo; }

    public List<Carro> listar() { return repo.findAll(); }
    public Carro buscar(Long id) { return repo.findById(id).orElse(null); }
    public Carro salvar(Carro c) { return repo.save(c); }
    public void deletar(Long id) { repo.deleteById(id); }
}
