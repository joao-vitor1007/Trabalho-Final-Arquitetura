package com.trabalho.senai.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.trabalho.senai.model.Ingresso;
import com.trabalho.senai.repository.IngressoRepository;

import java.util.List;

@Service
public class IngressoService {

    private final IngressoRepository repository;

    public IngressoService(IngressoRepository repository) {
        this.repository = repository;
    }

    public Ingresso create(Ingresso entity) {
        return repository.save(entity);
    }

    public List<Ingresso> findAll() {
        return repository.findAll();
    }

    public Ingresso findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ingresso não encontrado com o ID: " + id));
    }

    public Ingresso update(Long id, Ingresso entityDetails) {
        Ingresso existing = findById(id);

        if (entityDetails.getTipo() != null)
            existing.setTipo(entityDetails.getTipo());
        if (entityDetails.getValor() != null)
            existing.setValor(entityDetails.getValor());
        if (entityDetails.getQuantidade() != null)
            existing.setQuantidade(entityDetails.getQuantidade());
        if (entityDetails.getDataValidade() != null)
            existing.setDataValidade(entityDetails.getDataValidade());

        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Impossível deletar. Ingresso não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    public Ingresso encerrarVenda(Long id) {
        Ingresso ingresso = findById(id);
        ingresso.setVendaAtiva(false);
        return repository.save(ingresso);
    }
}