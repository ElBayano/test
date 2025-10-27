package com.snsolutions.vidaplus.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

// Esta classe implementa os métodos CRUD, evitando duplicação.
// As classes específicas (ex: PacienteService) irão estender esta classe.
@Transactional(readOnly = true)

public abstract class AbstractCrudService<T, ID> implements CrudService<T, ID> {

	// Referência genérica ao repositório.
	private final JpaRepository<T, ID> repository;

	/**
	 * Construtor que recebe o repositório específico (DAO) via injeção.
	 * 
	 * @param repository O JpaRepository específico para a entidade T.
	 */
	protected AbstractCrudService(JpaRepository<T, ID> repository) {
		this.repository = repository;
	}

	// --- Implementação dos métodos CRUD ---

	@Override
	@Transactional
	public T save(T entity) {
		// Usa o método save() do JPA para salvar uma nova entidade.
		return repository.save(entity);
	}

	@Override
	@Transactional
	public Optional<T> update(ID id, T entity) {
        if (!repository.existsById(id)) {
            return Optional.empty(); 
        }
        T updatedEntity = repository.save(entity);
        return Optional.of(updatedEntity);
	}

	@Override
	public Optional<T> findById(ID id) {
		// CORREÇÃO: Usa orElse(null) para retornar a entidade ou null se não for
		// encontrada.
		return repository.findById(id);
	}

	@Override
	public List<T> findAll() {
		return repository.findAll();
	}

	@Override
	@Transactional
	public void deleteById(ID id) {
		// Usa o método deleteById() do JPA.
		repository.deleteById(id);
	}

}
