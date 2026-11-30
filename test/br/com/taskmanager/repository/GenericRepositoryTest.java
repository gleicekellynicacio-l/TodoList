package br.com.taskmanager.repository;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GenericRepositoryTest {

    @Test
    void deveAdicionarElemento() {
        GenericRepository<String> repository = new GenericRepository<>();

        repository.adicionar("Estudar Java");

        assertEquals(1, repository.quantidade());
        assertTrue(repository.existe("Estudar Java"));
    }

    @Test
    void deveRemoverElemento() {
        GenericRepository<String> repository = new GenericRepository<>();

        repository.adicionar("Estudar Java");
        repository.remover("Estudar Java");

        assertEquals(0, repository.quantidade());
    }

    @Test
    void deveListarElementos() {
        GenericRepository<String> repository = new GenericRepository<>();

        repository.adicionar("Tarefa 1");
        repository.adicionar("Tarefa 2");

        assertEquals(2, repository.listar().size());
    }

    @Test
    void deveAdicionarTodosOsElementos() {

        GenericRepository<String> repository = new GenericRepository<>();

        java.util.List<String> tarefas = java.util.List.of(
                "Estudar Java",
                "Estudar SQL",
                "Praticar Generics"
        );

        repository.adicionarTodos(tarefas);

        assertEquals(3, repository.quantidade());
        assertTrue(repository.existe("Estudar Java"));
        assertTrue(repository.existe("Estudar SQL"));
        assertTrue(repository.existe("Praticar Generics"));
    }

    @Test
    void deveCopiarElementosParaOutraColecao() {

        GenericRepository<String> repository = new GenericRepository<>();

        repository.adicionar("Estudar Java");
        repository.adicionar("Estudar SQL");

        java.util.List<Object> destino = new java.util.ArrayList<>();

        repository.copiarPara(destino);

        assertEquals(2, destino.size());
        assertTrue(destino.contains("Estudar Java"));
        assertTrue(destino.contains("Estudar SQL"));
    }

    @Test
    void deveContarElementosDeQualquerColecao() {

        java.util.List<String> tarefas = java.util.List.of(
                "Java",
                "SQL"
        );

        java.util.List<Integer> numeros = java.util.List.of(
                10,
                20,
                30
        );

        GenericRepository<String> repository = new GenericRepository<>();

        assertEquals(2, repository.quantidadeDeElementos(tarefas));
        assertEquals(3, repository.quantidadeDeElementos(numeros));
    }
}