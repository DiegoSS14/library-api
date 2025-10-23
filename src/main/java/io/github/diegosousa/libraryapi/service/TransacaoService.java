package io.github.diegosousa.libraryapi.service;

import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.model.GeneroLivro;
import io.github.diegosousa.libraryapi.model.Livro;
import io.github.diegosousa.libraryapi.repository.AutorRepository;
import io.github.diegosousa.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransacaoService {

    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void atualizarSemAtualizar() {
        var livro = livroRepository
                .findById(UUID.fromString("c878523e-f01c-42c2-973e-949be8665e00"))
                .orElse(null);

        livro.setDataPublicacao(LocalDate.of(2052, 10, 30));
        livro.setTitulo("A outra face do Universo");

        // Aqui o Spring está em modo managed, então não tem necessidade de executar repository.save() porque ele já envia automaticamente todas as alterações da entity para o banco
//        livroRepository.save(livro);
    }

    @Transactional
    public void executar() {

        // Salva autor
        Autor autor = new Autor();
        autor.setNome("Superman Oliveira");
        autor.setDataNascimento(LocalDate.of(2003, 5, 19));
        autor.setNacionalidade("Norte Americano");

        autorRepository.save(autor);


        // Salva livro
        Livro livro = new Livro();
        livro.setTitulo("Livro do Superman");
        livro.setIsbn("3554-6577");
        livro.setGenero(GeneroLivro.CIENCIA);
        livro.setDataPublicacao(LocalDate.of(2018, 2, 5));
        livro.setPreco(BigDecimal.valueOf(45.1));
        livro.setAutor(autor);

        livroRepository.save(livro);

//        if (autor.getNome() == "Superman Oliveira") {
//            throw new RuntimeException("Rollback");
//        }
    }
}
