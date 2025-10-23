package io.github.diegosousa.libraryapi.service;

import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.repository.AutorRepository;
import org.springframework.stereotype.Service;
import io.github.diegosousa.libraryapi.validator.AutorValidator;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service // A Service é como se fosse o intermediário entre o fornecedor e o vendedor, o vendedor seria a controller
public class AutorService {

    private final AutorRepository repository;
    private final AutorValidator autorvalidator;

    public AutorService(AutorRepository repository, AutorValidator autorvalidator) {
        this.repository = repository;
        this.autorvalidator = autorvalidator;
    }

    public Autor salvar(Autor autor) {
        this.autorvalidator.validar(autor);
        return repository.save(autor);
    }

    public void atualizar(Autor autor) {
        if (autor.getId() == null) {
            throw new IllegalArgumentException("Para atualizar o autor, é necessário que ele já esteja cadastrado na base.");
        }
        this.autorvalidator.validar(autor);
        repository.save(autor);
    }

    public Optional<Autor> findById(UUID id) {
        return repository.findById(id);
    }

    public void deleteById(UUID id) {
        repository.deleteById(id);
    }

    public List<Autor> buscar(String nome, String nacionalidade) {

        if (nome != null) {
            return repository.findByNome(nome);
        }

        if (nacionalidade != null) {
            return repository.findByNacionalidade(nacionalidade);
        }

        if (nome != null && nacionalidade != null) {
            return repository.findByNomeAndNacionalidade(nome, nacionalidade);
        }

        return repository.findAll();
    }
}
