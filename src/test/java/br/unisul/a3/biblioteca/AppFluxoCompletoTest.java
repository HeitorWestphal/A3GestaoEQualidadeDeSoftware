package br.unisul.a3.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.unisul.a3.biblioteca.dominio.Leitor;
import br.unisul.a3.biblioteca.dominio.Livro;
import br.unisul.a3.biblioteca.repositorio.EmprestimoRepositorio;
import br.unisul.a3.biblioteca.repositorio.LeitorRepositorio;
import br.unisul.a3.biblioteca.repositorio.LivroRepositorio;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * Fluxo completo da biblioteca usando somente o menu: os repositórios começam vazios
 * e todos os dados entram pela entrada simulada, como na demonstração.
 */
class AppFluxoCompletoTest {

    private static final String ISBN = "9788535914849";
    private static final String CPF = "529.982.247-25";

    @Test
    void deveCadastrarEmprestarRecusarEDevolverPeloMenu() {
        LivroRepositorio livroRepositorio = new LivroRepositorio();
        LeitorRepositorio leitorRepositorio = new LeitorRepositorio();
        EmprestimoRepositorio emprestimoRepositorio = new EmprestimoRepositorio();
        String entrada = String.join("\n",
                "1", "Dom Casmurro", "Machado de Assis", ISBN, "1899", "1",
                "4", "Ana Souza", CPF, "ana@exemplo.com",
                "5", CPF, ISBN,
                "2", "2", "casmurro",
                "5", CPF, ISBN,
                "2", "2", "casmurro",
                "6", CPF, ISBN,
                "2", "2", "casmurro",
                "7", CPF,
                "0",
                "");

        String saida = executar(new App(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)),
                livroRepositorio, leitorRepositorio, emprestimoRepositorio));

        assertNaOrdem(saida,
                "Livro cadastrado: Dom Casmurro",
                "Leitor cadastrado: Ana Souza",
                "Empréstimo registrado: Dom Casmurro",
                "[0/1 disponíveis]",
                "Erro: Livro indisponível",
                "[0/1 disponíveis]",
                "Devolução registrada. Sem multa.",
                "[1/1 disponíveis]",
                "Situação: Devolvido",
                "Encerrando o sistema.");

        Livro livro = livroRepositorio.buscarPorIsbn(ISBN).orElseThrow();
        Leitor leitor = leitorRepositorio.buscarPorCpf("52998224725").orElseThrow();
        assertEquals(1, livro.getQuantidadeDisponivel());
        assertTrue(emprestimoRepositorio.listarAtivosPorLeitor(leitor).isEmpty());
    }

    @Test
    void recusaPeloMenuNaoDeveAlterarDisponibilidadeNemCriarEmprestimo() {
        LivroRepositorio livroRepositorio = new LivroRepositorio();
        LeitorRepositorio leitorRepositorio = new LeitorRepositorio();
        EmprestimoRepositorio emprestimoRepositorio = new EmprestimoRepositorio();
        String entrada = String.join("\n",
                "1", "Dom Casmurro", "Machado de Assis", ISBN, "1899", "1",
                "4", "Ana Souza", CPF, "ana@exemplo.com",
                "4", "Beto Lima", "390.533.447-05", "beto@exemplo.com",
                "5", CPF, ISBN,
                "5", "390.533.447-05", ISBN,
                "0",
                "");

        String saida = executar(new App(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)),
                livroRepositorio, leitorRepositorio, emprestimoRepositorio));

        assertTrue(saida.contains("Erro: Livro indisponível"));
        Leitor recusado = leitorRepositorio.buscarPorCpf("39053344705").orElseThrow();
        assertEquals(0, livroRepositorio.buscarPorIsbn(ISBN).orElseThrow().getQuantidadeDisponivel());
        assertTrue(emprestimoRepositorio.listarAtivosPorLeitor(recusado).isEmpty());
    }

    private static void assertNaOrdem(String saida, String... trechos) {
        int posicao = 0;
        for (String trecho : trechos) {
            int encontrado = saida.indexOf(trecho, posicao);
            assertFalse(encontrado < 0, "Não encontrado na ordem esperada: " + trecho);
            posicao = encontrado + trecho.length();
        }
    }

    private static String executar(App app) {
        ByteArrayOutputStream saida = new ByteArrayOutputStream();
        PrintStream saidaOriginal = System.out;

        try (PrintStream saidaCapturada = new PrintStream(saida, true, StandardCharsets.UTF_8)) {
            System.setOut(saidaCapturada);
            app.executar();
        } finally {
            System.setOut(saidaOriginal);
        }

        return saida.toString(StandardCharsets.UTF_8);
    }
}
