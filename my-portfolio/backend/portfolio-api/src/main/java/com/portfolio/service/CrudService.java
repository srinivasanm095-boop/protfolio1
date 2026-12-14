package com.portfolio.service;

import com.portfolio.dto.*;
import com.portfolio.entity.*;
import com.portfolio.repository.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

public abstract class CrudService<E, D> {
    private final JpaRepository<E, Long> repo;
    protected CrudService(JpaRepository<E, Long> repo) { this.repo = repo; }
    protected abstract E newEntity();
    protected abstract void apply(D dto, E entity);
    protected abstract D toDto(E entity);

    public List<D> all() { return repo.findAll().stream().map(this::toDto).toList(); }
    public D get(Long id) { return toDto(find(id)); }
    public D create(D dto) { return save(dto, newEntity()); }
    public D update(Long id, D dto) { return save(dto, find(id)); }
    public void delete(Long id) { repo.delete(find(id)); }

    private D save(D dto, E e) { apply(dto, e); return toDto(repo.save(e)); }
    private E find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }
}
