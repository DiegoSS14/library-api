package io.github.diegosousa.libraryapi.validator;

import io.github.diegosousa.libraryapi.exceptions.RegistroDuplicadoException;
import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.repository.AutorRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AutorValidator {

    private AutorRepository repository;

    public AutorValidator(AutorRepository repository) {
        this.repository = repository;
    }

    public void validar(Autor autor) {
        if (existeAutorCadastrado(autor)) {
            throw new RegistroDuplicadoException("Autor já cadastrado!");
        }
    }

    private boolean existeAutorCadastrado(Autor autor) {
        Optional<Autor> autorEncontrado = repository.findByNomeAndDataNascimentoAndNacionalidade(
                autor.getNome(),
                autor.getDataNascimento(),
                autor.getNacionalidade()
        );

        if (autor.getId() == null) return autorEncontrado.isPresent();

        return !autor.getId().equals(autorEncontrado.get().getId()) && autorEncontrado.isPresent();
    }

    public void existeAutorCadastradoById(Autor autor) {
        List<Autor> AutorbyNome = repository.findByNome(autor.getNome());
        boolean AutorById = repository.existsById(autor.getId());

        if (!AutorById) throw new RuntimeException("Operação não permitida!");
        if (!AutorbyNome.isEmpty()) throw new RegistroDuplicadoException("Esse nome já está em uso!");
    }
}
