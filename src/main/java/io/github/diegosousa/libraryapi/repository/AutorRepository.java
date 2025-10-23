package io.github.diegosousa.libraryapi.repository;

import io.github.diegosousa.libraryapi.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository // Essa anotação é opcional porque a classe já estende de JpaRepository
public interface AutorRepository extends JpaRepository<Autor, UUID> {

    public List<Autor> findByNome(String nome);

    public List<Autor> findByNacionalidade(String nacionalidade);

    public List<Autor> findByNomeAndNacionalidade(String nome, String nacionalidade);

    public Optional<Autor> findByNomeAndDataNascimentoAndNacionalidade(String nome, LocalDate dataNascimento, String nacionalidade);
}
