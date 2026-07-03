package com.trabalho.senai.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.trabalho.senai.model.Local;
import com.trabalho.senai.repository.LocalRepository;

import java.util.List;

@Service
public class LocalService {

    private final LocalRepository repository;

    public LocalService(LocalRepository repository) {
        this.repository = repository;
    }

    public Local create(Local entity) {
        return repository.save(entity);
    }

    public List<Local> findAll() {
        return repository.findAll();
    }

    public Local findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Local não encontrado com o ID: " + id));
    }

    public Local update(Long id, Local entityDetails) {
        Local existing = findById(id);

        if (entityDetails.getNome() != null)
            existing.setNome(entityDetails.getNome());
        if (entityDetails.getEndereco() != null)
            existing.setEndereco(entityDetails.getEndereco());
        if (entityDetails.getCidade() != null)
            existing.setCidade(entityDetails.getCidade());
        if (entityDetails.getCapacidadeMaxima() != null)
            existing.setCapacidadeMaxima(entityDetails.getCapacidadeMaxima());

        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Impossível deletar. Local não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    public Local bloquearLocal(Long id) {
        Local local = findById(id);
        local.setDisponivel(false);
        return repository.save(local);
    }
}
