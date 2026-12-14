package com.portfolio.controller;

import com.portfolio.dto.*;
import com.portfolio.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

public abstract class CrudController<D> {
    private final CrudService<?, D> service;
    protected CrudController(CrudService<?, D> service) { this.service = service; }
    @GetMapping public List<D> all() { return service.all(); }
    @GetMapping("/{id}") public D get(@PathVariable Long id) { return service.get(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public D create(@Valid @RequestBody D dto) { return service.create(dto); }
    @PutMapping("/{id}") public D update(@PathVariable Long id, @Valid @RequestBody D dto) { return service.update(id, dto); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
}
