package io.github.douglaslopez01.portfolio;

import io.github.douglaslopez01.portfolio.conteudo.Conteudo;
import io.github.douglaslopez01.portfolio.modelo.Portfolio;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Year;
import java.util.List;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

/**
 * Gera o site estático do portfólio.
 *
 * <p>Lê o conteúdo de {@link Conteudo}, preenche o template Thymeleaf
 * {@code templates/index.html} e grava o HTML final junto com o CSS,
 * o JavaScript e o ícone na pasta de saída.
 *
 * <p>Uso: {@code java GeradorSite [pasta-de-saida]} (padrão: {@code target/site}).
 */
public final class GeradorSite {

    /** Arquivos estáticos copiados de {@code src/main/resources/static} para o site. */
    static final List<String> ARQUIVOS_ESTATICOS = List.of("css/styles.css", "js/main.js", "favicon.svg");

    private final TemplateEngine motor;

    public GeradorSite() {
        var resolvedor = new ClassLoaderTemplateResolver();
        resolvedor.setPrefix("templates/");
        resolvedor.setSuffix(".html");
        resolvedor.setTemplateMode(TemplateMode.HTML);
        resolvedor.setCharacterEncoding(StandardCharsets.UTF_8.name());

        motor = new TemplateEngine();
        motor.setTemplateResolver(resolvedor);
    }

    public static void main(String[] args) {
        Path saida = Path.of(args.length > 0 ? args[0] : "target/site");
        Path pagina = new GeradorSite().gerar(Conteudo.carregar(), saida);
        System.out.println("Site gerado em " + pagina.toAbsolutePath());
    }

    /** Transforma o conteúdo em HTML, sem gravar nada no disco. */
    public String renderizar(Portfolio portfolio) {
        var contexto = new Context();
        contexto.setVariable("p", portfolio);
        contexto.setVariable("ano", Year.now().getValue());
        return motor.process("index", contexto);
    }

    /** Gera o site completo na pasta de saída e devolve o caminho do index.html. */
    public Path gerar(Portfolio portfolio, Path saida) {
        try {
            Files.createDirectories(saida);
            Path pagina = saida.resolve("index.html");
            Files.writeString(pagina, renderizar(portfolio), StandardCharsets.UTF_8);
            for (String arquivo : ARQUIVOS_ESTATICOS) {
                copiarEstatico(arquivo, saida.resolve(arquivo));
            }
            return pagina;
        } catch (IOException e) {
            throw new UncheckedIOException("Não foi possível gerar o site em " + saida, e);
        }
    }

    private static void copiarEstatico(String arquivo, Path destino) throws IOException {
        try (InputStream origem = GeradorSite.class.getClassLoader().getResourceAsStream("static/" + arquivo)) {
            if (origem == null) {
                throw new IOException("Arquivo estático não encontrado: static/" + arquivo);
            }
            Files.createDirectories(destino.getParent());
            Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
