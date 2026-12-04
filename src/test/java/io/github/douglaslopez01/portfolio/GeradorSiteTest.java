package io.github.douglaslopez01.portfolio;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.douglaslopez01.portfolio.conteudo.Conteudo;
import io.github.douglaslopez01.portfolio.modelo.Portfolio;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Gera o site de verdade numa pasta temporária e confere o resultado.
 */
class GeradorSiteTest {

    private static Portfolio portfolio;
    private static String html;

    @BeforeAll
    static void gerarUmaVez() {
        portfolio = Conteudo.carregar();
        html = new GeradorSite().renderizar(portfolio);
    }

    @Test
    @DisplayName("A página tem todas as seções do menu")
    void todasAsSecoes() {
        for (String id : new String[] {"inicio", "sobre", "habilidades", "projetos", "experiencia", "contato"}) {
            assertTrue(html.contains("id=\"" + id + "\""), "falta a seção #" + id);
        }
    }

    @Test
    @DisplayName("Todo o conteúdo aparece na página")
    void conteudoAparece() {
        assertAll(
                () -> assertTrue(html.contains(portfolio.perfil().nomeCompleto())),
                () -> portfolio.projetos().forEach(p -> assertTrue(html.contains(p.titulo()), p.titulo())),
                () -> portfolio.trajetoria().forEach(e -> assertTrue(html.contains(e.titulo()), e.titulo())),
                () -> portfolio.cursos().forEach(c -> assertTrue(html.contains(c.nome()), c.nome())));
    }

    @Test
    @DisplayName("Nenhum atributo do Thymeleaf sobra no HTML final")
    void semRestosDoTemplate() {
        assertFalse(html.contains("th:"), "sobrou atributo th: no HTML");
        assertFalse(html.contains("${"), "sobrou expressão ${...} no HTML");
    }

    @Test
    @DisplayName("Os cargos vão para o efeito de digitação")
    void cargosNoEfeitoDeDigitacao() {
        String esperado = "data-cargos=\"" + String.join("|", portfolio.perfil().cargos()) + "\"";
        assertTrue(html.contains(esperado));
    }

    @Test
    @DisplayName("Gera index.html e copia CSS, JavaScript e ícone")
    void gravaOsArquivos(@TempDir Path pasta) throws IOException {
        Path pagina = new GeradorSite().gerar(portfolio, pasta);

        assertTrue(Files.size(pagina) > 0);
        for (String arquivo : GeradorSite.ARQUIVOS_ESTATICOS) {
            assertTrue(Files.exists(pasta.resolve(arquivo)), "não copiou " + arquivo);
        }
    }
}
