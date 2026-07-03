package com.trabalho.senai.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.trabalho.senai.model.Categoria;
import com.trabalho.senai.repository.CategoriaRepository;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public Categoria create(Categoria entity) {
        return repository.save(entity);
    }

    public List<Categoria> findAll() {
        return repository.findAll();
    }

    public Categoria findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria não encontrada com o ID: " + id));
    }

    public Categoria update(Long id, Categoria entityDetails) {
        Categoria existing = findById(id);

        if (entityDetails.getNome() != null)
            existing.setNome(entityDetails.getNome());
        if (entityDetails.getDescricao() != null)
            existing.setDescricao(entityDetails.getDescricao());
        if (entityDetails.getCorHex() != null)
            existing.setCorHex(entityDetails.getCorHex());
        if (entityDetails.getStatus() != null)
            existing.setStatus(entityDetails.getStatus());

        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Impossível deletar. Categoria não encontrada com o ID: " + id);
        }
        repository.deleteById(id);
    }

    public Categoria alterarStatus(Long id) {
        Categoria categoria = findById(id);
        String novoStatus = "ATIVO".equalsIgnoreCase(categoria.getStatus()) ? "INATIVO" : "ATIVO";
        categoria.setStatus(novoStatus);
        return repository.save(categoria);
    }
}