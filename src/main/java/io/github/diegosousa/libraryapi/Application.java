package io.github.diegosousa.libraryapi;

import io.github.diegosousa.libraryapi.model.Autor;
import io.github.diegosousa.libraryapi.repository.AutorRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.time.LocalDate;

@SpringBootApplication
@EnableJpaAuditing
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
//		AutorRepository repository = context.getBean(AutorRepository.class);
//
//		exemploSalvarRegistro(repository);
	}

	// O ideal não é fazer a operação dessa maneira, mas serve como exemplo pra mostrar que é possível
//	public static void exemploSalvarRegistro(AutorRepository autorRepository) {
//		Autor autor = new Autor();
//		autor.setNome("Diego Sousa");
//		autor.setNacionalidade("Brasileiro");
//		autor.setDataNascimento(LocalDate.of(2003, 5, 19));
//
//		var autorSalvo = autorRepository.save(autor);
//		System.out.println("Autor salvo: " + autorSalvo);
//	}

}
