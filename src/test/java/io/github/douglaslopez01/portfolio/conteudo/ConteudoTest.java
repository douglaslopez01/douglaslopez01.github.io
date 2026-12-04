package io.github.douglaslopez01.portfolio.conteudo;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.douglaslopez01.portfolio.modelo.Portfolio;
import io.github.douglaslopez01.portfolio.modelo.Projeto;
import io.github.douglaslopez01.portfolio.modelo.Tipo;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Garante que o conteúdo do portfólio está completo e consistente
 * antes de virar site — um erro de digitação aqui quebra o build, não o site.
 */
class ConteudoTest {

    private final Portfolio portfolio = Conteudo.carregar();

    @Test
    @DisplayName("Perfil tem nome, e-mail válido e links em HTTPS")
    void perfilCompleto() {
        var perfil = portfolio.perfil();
        assertAll(
                () -> assertFalse(perfil.nome().isBlank()),
                () -> assertFalse(perfil.cargos().isEmpty(), "precisa de pelo menos um cargo"),
                () -> assertTrue(perfil.email().matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"), "e-mail inválido"),
                () -> assertTrue(perfil.github().startsWith("https://")),
                () -> assertTrue(perfil.linkedin().startsWith("https://")));
    }

    @Test
    @DisplayName("Nenhum cargo menciona full stack: o foco é Java back-end")
    void cargosSemFullStack() {
        assertTrue(portfolio.perfil().cargos().stream()
                .noneMatch(c -> c.toLowerCase().contains("full stack")));
    }

    @Test
    @DisplayName("Todo projeto tem título, descrição, tecnologias e cores válidas")
    void projetosCompletos() {
        assertFalse(portfolio.projetos().isEmpty());
        for (Projeto p : portfolio.projetos()) {
            assertAll(p.titulo(),
                    () -> assertFalse(p.titulo().isBlank()),
                    () -> assertFalse(p.descricao().isBlank()),
                    () -> assertFalse(p.tecnologias().isEmpty(), "sem tecnologias"),
                    () -> assertTrue(p.corInicial().matches("#[0-9A-Fa-f]{6}"), "cor inicial inválida"),
                    () -> assertTrue(p.corFinal().matches("#[0-9A-Fa-f]{6}"), "cor final inválida"),
                    () -> assertTrue(linkValido(p.demo()), "link de demo inválido"),
                    () -> assertTrue(linkValido(p.codigo()), "link de código inválido"));
        }
    }

    @Test
    @DisplayName("O primeiro projeto é em Java")
    void primeiroProjetoEmJava() {
        assertTrue(portfolio.projetos().getFirst().tecnologias().stream().anyMatch(t -> t.startsWith("Java")));
    }

    @Test
    @DisplayName("Existe projeto feito para cliente real")
    void temProjetoDeCliente() {
        assertTrue(portfolio.projetos().stream().anyMatch(p -> p.tipo() == Tipo.CLIENTE));
    }

    @Test
    @DisplayName("Só existe um grupo 'em aprendizado' e ele é o último")
    void emAprendizadoPorUltimo() {
        var grupos = portfolio.habilidades();
        assertEquals(1, grupos.stream().filter(g -> g.emAprendizado()).count());
        assertTrue(grupos.getLast().emAprendizado());
    }

    @Test
    @DisplayName("Nenhuma tecnologia aparece ao mesmo tempo como dominada e em aprendizado")
    void semHabilidadeDuplicada() {
        var vistas = new HashSet<String>();
        List<String> repetidas = portfolio.habilidades().stream()
                .flatMap(g -> g.itens().stream())
                .filter(item -> !vistas.add(item.toLowerCase()))
                .toList();
        assertTrue(repetidas.isEmpty(), "repetidas: " + repetidas);
    }

    @Test
    @DisplayName("Trajetória e cursos não têm campos vazios")
    void trajetoriaECursos() {
        Stream.of(portfolio.trajetoria().stream().map(e -> e.periodo() + e.titulo() + e.local()),
                        portfolio.cursos().stream().map(c -> c.nome() + c.plataforma()))
                .flatMap(s -> s)
                .forEach(texto -> assertFalse(texto.isBlank()));
    }

    private static boolean linkValido(String link) {
        return link.isEmpty() || link.startsWith("https://");
    }
}
