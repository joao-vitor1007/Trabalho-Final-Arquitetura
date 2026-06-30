package com.trabalho.senai.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.trabalho.senai.model.Evento;
import com.trabalho.senai.repository.EventoRepository;

import java.util.List;

@Service
public class EventoService {

    private final EventoRepository repository;

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    public Evento create(Evento entity) {
        return repository.save(entity);
    }

    public List<Evento> findAll() {
        return repository.findAll();
    }

    public Evento findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Evento não encontrado com o ID: " + id));
    }

    public Evento update(Long id, Evento entityDetails) {
        Evento existing = findById(id);

        if (entityDetails.getTitulo() != null)
            existing.setTitulo(entityDetails.getTitulo());
        if (entityDetails.getJsonDescricao() != null)
            existing.setJsonDescricao(entityDetails.getJsonDescricao());
        if (entityDetails.getDataHora() != null)
            existing.setDataHora(entityDetails.getDataHora());
        if (entityDetails.getCapacidade() != null)
            existing.setCapacidade(entityDetails.getCapacidade());
        if (entityDetails.getPreco() != null)
            existing.setPreco(entityDetails.getPreco());

        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Impossível deletar. Evento não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    public Evento encerrarEvento(Long id) {
        Evento evento = findById(id);
        evento.setStatus("ENCERRADO");
        return repository.save(evento);
    }
}