package io.github.diegosousa.libraryapi.repository;

import io.github.diegosousa.libraryapi.service.TransacaoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
public class TransacoesTest {

    @Autowired
    private TransacaoService transacaoService;

    @Test
    @Transactional
    void transacaoSimples() {
        transacaoService.executar();
    }

    @Test
    @Transactional
    void transacaoEstadoManaged() {
        transacaoService.atualizarSemAtualizar();
    }
}
