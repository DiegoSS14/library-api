package io.github.diegosousa.libraryapi.controller;

import io.github.diegosousa.libraryapi.controller.dto.AutorDTO;
import io.github.diegosousa.libraryapi.controller.dto.ErroResposta;
import io.github.diegosousa.libraryapi.exceptions.RegistroDuplicadoException;
import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.service.AutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController // A controller é como se fosse o vendedor, ela fala com a service que é o vendedor, para ela entrar em contato com o fornecedor que é a repository e pegar o produto que ela quer
@RequestMapping("/autores")
public class AutorController {

    AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @RequestMapping(method = {RequestMethod.POST})
    public ResponseEntity<Object> salvar(@RequestBody AutorDTO autor) {
        try {
        Autor autorEntity = autor.mapearParaAutor();
        service.salvar(autorEntity);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(autorEntity.getId())
                .toUri();

            return ResponseEntity.created(location).build();
        } catch (RegistroDuplicadoException e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }

    @GetMapping("{id}")
    ResponseEntity<AutorDTO> obterPorId(@PathVariable("id") String id) {
        var idAutor = UUID.fromString(id);
        Optional<Autor> autorOptional = service.findById(idAutor);

        if (autorOptional.isPresent()) {
            Autor autor = autorOptional.get();
            AutorDTO autorDTO = new AutorDTO(
                    autor.getId(),
                    autor.getNome(),
                    autor.getDataNascimento(),
                    autor.getNacionalidade()
            );
            return ResponseEntity.ok(autorDTO);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> excluirAutor(@PathVariable String id) {
        UUID idAutor = UUID.fromString(id);

        Optional<Autor> autorOptional = service.findById(idAutor);

        if (autorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.deleteById(idAutor);
        return ResponseEntity.status(204).build();

    }

    @GetMapping
    ResponseEntity<List<AutorDTO>> pesquisar(
            @RequestParam(value = "nome", required = false) String nome,
            @RequestParam(value = "nacionalidade", required = false) String nacionalidade) {

        List<Autor> resultado = service.buscar(nome, nacionalidade);

        List<AutorDTO> lista = resultado.stream().map(autor -> new AutorDTO(
                autor.getId(),
                autor.getNome(),
                autor.getDataNascimento(),
                autor.getNacionalidade()))
                .collect(Collectors.toList());

        return ResponseEntity.ok(lista);
    }

    @PutMapping("{id}")
    ResponseEntity<Object> atualizar(
            @PathVariable("id") String id,
            @RequestBody AutorDTO dto) {
        try {
        UUID idAutor = UUID.fromString(id);
        Optional<Autor> autorOptional = service.findById(idAutor);

        if (autorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var autor = autorOptional.get();
        autor.setNome(dto.nome());
        autor.setNacionalidade(dto.nacionalidade());
        autor.setDataNascimento(dto.dataNascimento());

        service.atualizar(autor);
        return ResponseEntity.noContent().build();

        } catch (RegistroDuplicadoException e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }
}
