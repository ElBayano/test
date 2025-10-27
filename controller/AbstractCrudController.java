package com.snsolutions.vidaplus.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.snsolutions.vidaplus.services.CrudService;

public abstract class AbstractCrudController<T, ID> {

    private final CrudService<T, ID> crudService;


    protected AbstractCrudController(CrudService<T, ID> crudService) {
        this.crudService = crudService;
    }


    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')") 
    public ResponseEntity<T> create(@RequestBody T entity) {
        T savedEntity = crudService.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')") 
    public ResponseEntity<T> update(@PathVariable ID id, @RequestBody T entity) {
        return crudService.update(id, entity) 
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()") 
    public ResponseEntity<T> findById(@PathVariable ID id){
        return crudService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }



    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<T>> findAll() {
        List<T> entities = crudService.findAll();
        return ResponseEntity.ok(entities);
    }

 
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')") 
    public ResponseEntity<Void> delete(@PathVariable ID id) {
        if (crudService.findById(id).isPresent()) { 
            crudService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
