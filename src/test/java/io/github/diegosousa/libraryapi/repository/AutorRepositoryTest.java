package io.github.diegosousa.libraryapi.repository;

import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.model.GeneroLivro;
import io.github.diegosousa.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    public void salvarTest() {
        Autor autor = new Autor();
        autor.setNome("Facista");
        autor.setDataNascimento(LocalDate.of(2003, 5, 19));
        autor.setNacionalidade("Russo");

        var autorSalvo = repository.save(autor);
        System.out.println(autorSalvo);
    }

    @Test
    public void atualizarTest() {
        var id = UUID.fromString("bbadeffb-6f75-43aa-b2a3-8743b6d5899e");

        Optional<Autor> possivelAutor = repository.findById(id);

        if (possivelAutor.isPresent()) {

            Autor autorEncontrado = possivelAutor.get();
            System.out.println("Autor encontrado: ");
            System.out.println(autorEncontrado);

            autorEncontrado.setNome("André");
            autorEncontrado.setDataNascimento(LocalDate.of(2000, 3, 28));

            repository.save(autorEncontrado);
        }
    }

    @Test
    public void listarTest() {
        List<Autor> autores = repository.findAll();
        autores.forEach(System.out::println);
    }

    @Test
    public void countTest() {
        System.out.println("Contagem de autores " + repository.count());
    }

    @Test
    public void deleteByIdTest() {
        var id = UUID.fromString("0df0a50d-530c-4317-bcd7-dc5342e941e1");
        repository.deleteById(id);
    }

    @Test
    public void deleteTest() {
        var id = UUID.fromString("351a234f-8326-49a1-b0c4-838fff64aecc"); // Ao deletar tem que pegar outro id se quiser usar de novo
        var autor = repository.findById(id).get();
        repository.delete(autor);
    }

    @Test
    void salvarAutorComLivrosTest() {

        Autor autor = new Autor();
        autor.setNome("Antonio Fraga");
        autor.setNacionalidade("Brasileiro");
        autor.setDataNascimento(LocalDate.of(1985, 12, 3));

        Livro livro = new Livro();
        livro.setTitulo("A última tempestade do ano");
        livro.setIsbn("9999-6577");
        livro.setGenero(GeneroLivro.MISTERIO);
        livro.setDataPublicacao(LocalDate.of(2013, 6, 10));
        livro.setPreco(BigDecimal.valueOf(80.9));
        livro.setAutor(autor);

        Livro livro2 = new Livro();
        livro2.setTitulo("A outra face do planeta");
        livro2.setIsbn("8888-6577");
        livro2.setGenero(GeneroLivro.CIENCIA);
        livro2.setDataPublicacao(LocalDate.of(2006, 1, 25));
        livro2.setPreco(BigDecimal.valueOf(120.5));
        livro2.setAutor(autor);

        autor.setLivros(List.of(livro, livro2));
//        livroRepository.saveAll(autor.getLivros());
        repository.save(autor);
    }

    @Test
    @Transactional
    void listarLivrosAutorTest() {
        UUID id = UUID.fromString("6e0e0844-9047-44fb-b96f-fabbfe1886d7");
        var autor = repository.findById(id).get();

        // Buscar os livros do autor
        List<Livro> livrosLista = livroRepository.findByAutor(autor);
        autor.setLivros(livrosLista);

        autor.getLivros().forEach(System.out::println);
    }
}
