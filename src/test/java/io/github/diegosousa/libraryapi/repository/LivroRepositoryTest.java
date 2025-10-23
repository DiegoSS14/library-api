package io.github.diegosousa.libraryapi.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.model.GeneroLivro;
import io.github.diegosousa.libraryapi.model.Livro;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class LivroRepositoryTest {

    /*
        OBS: Nos testes não tem necessidade usar modificadores de acesso porque nada
        vai ser instanciado fora daqui
    */

    @Autowired
    LivroRepository repository;

    @Autowired
    AutorRepository autorRepository;

    // @Test
    // void salvarTest() {
    // Livro livro = new Livro();
    // livro.setTitulo("A paciente silenciosa");
    // livro.setIsbn("3554-3225");
    // livro.setGenero(GeneroLivro.CIENCIA);
    // livro.setDataPublicacao(LocalDate.of(2018, 2, 5));
    // livro.setPreco(BigDecimal.valueOf(45.1));
    //
    // Autor autor = autorRepository
    // .findById(UUID.fromString("4a22f1d7-7323-4e90-9a5a-106ad4d82c57"))
    // .orElse(null);
    //
    // livro.setAutor(autor);
    //
    // repository.save(livro);
    // }

    @Test
    void salvarTest() {
        Livro livro = new Livro();
        livro.setTitulo("Mortadela");
        livro.setIsbn("3554-6577");
        livro.setGenero(GeneroLivro.CIENCIA);
        livro.setDataPublicacao(LocalDate.of(2018, 2, 5));
        livro.setPreco(BigDecimal.valueOf(45.1));

        Autor autor = new Autor();
        autor.setNome("Novo Autor");
        autor.setDataNascimento(LocalDate.of(1992, 10, 10));
        autor.setNacionalidade("Russo");

        livro.setAutor(autor);

        autorRepository.save(autor);

        // CASCADE
        // Não precisei persistir o autor manualmente antes de salvar o livro porque o
        // spring já cuidou disso pra mim
        repository.save(livro);
    }

    @Test
    void atualizarAutorLivro() {
        UUID id = UUID.fromString("bf512782-a98b-49e1-91ca-adf4834fa8cc");
        Livro livroParaAtualizar = repository.findById(id)
                .orElse(null);

        UUID idAutor = UUID.fromString("c7ec10e1-1829-424b-9937-3d207aa87e01");
        Autor autorAtualizado = autorRepository.findById(idAutor).orElse(null);

        livroParaAtualizar.setAutor(autorAtualizado);
        
        repository.save(livroParaAtualizar);
    }

    // @Test
    // void deletar() {
    // UUID id = UUID.fromString("c7ec10e1-1829-424b-9937-3d207aa87e01");
    // repository.deleteById(id);
    // }

    @Test
    void deletarCascade() {
        UUID id = UUID.fromString("cdcf3d82-fb56-4f0a-8f6a-758450c16b51");
        repository.deleteById(id);
    }

    @Test
    @Transactional /* Atributo usado para permitir que o Spring faça o select do autor somente quando e se precisar,
    esse atributo está sendo usado em conjunto com o fetch = FetchType.LAZY que está na anotação @ManyToOne */
    void buscarLivroTest() {
        UUID id = UUID.fromString("2b10a6f3-1178-4d3b-839f-2b59d72b3790");
        Livro livro = repository.findById(id).orElse(null);

        System.out.println("\nTitulo: " + livro.getTitulo());

        System.out.println("Genero: " + livro.getGenero());

        System.out.println("Isbn: " + livro.getIsbn());

        System.out.println("Autor: " + livro.getAutor().getNome() + "\n");
    }

    @Test
    void pesquisaPorTituloTest() {
        List<Livro> lista = repository.findByTitulo("UFO");
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisaPorIsbn() {
        Livro livro = repository.findByIsbn("9999-6577");
        System.out.println(livro);
    }

    @Test
    void pesquisarPorTituloEpreco() {
        var titulo = "A outra face do planeta";
        var preco = BigDecimal.valueOf(120.50);

        List<Livro> lista = repository.findByTituloAndPreco(titulo, preco);
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorTituloOuIsbn() {
        var titulo = "A outra face do planeta";
        var isbn = "9065-9875";

        List<Livro> lista = repository.findByTituloOrIsbn(titulo, isbn);
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorPrimeiraPalavraTitulo() {
        String titulo = "UFO";

        List<Livro> lista = repository.findByTituloLike(titulo);
        lista.forEach(System.out::println);
    }

    @Test
    void listarLivrosComQueryJPQL() {
        var resultados = repository.listarTodosPorTituloAndPreco();
        resultados.forEach(System.out::println);
    }

    @Test
    @Transactional
    void listarAutoresDosLivros() {
        var resultados = repository.listarAutoresDosLivros();
        resultados.forEach(System.out::println);
    }

    @Test
    void listarTitulosNaoRepetidosDosLivros() {
        var resultados = repository.listarNomesDiferentesLivros();
        resultados.forEach(System.out::println);
    }

    @Test
    void listarGenerosDeLivrosAutoresBrasileiros() {
        var resultados = repository.listarGenerosAutoresBrasileiros();
        resultados.forEach(System.out::println);
    }

    @Test
    void listarPorGenero() {
        var resultados = repository.findByGenero(GeneroLivro.CIENCIA, "data_publicacao");
        resultados.forEach(System.out::println);
    }

    @Test
    void listarPorGeneroPositionalParams() {
        var resultados = repository.findByGeneroPositionalParameters(GeneroLivro.CIENCIA, "data_publicacao");
        resultados.forEach(System.out::println);
    }

    @Test
    void deletePorGenero() {
        repository.deleteByGenero(GeneroLivro.MISTERIO);
    }

    @Test
    void uptadeDataDePublicacao() {
        LocalDate newDate = LocalDate.of(2025, 7, 31);
        repository.updateDataPublicacao(newDate);
    }
}