package io.github.douglaslopez01.portfolio.modelo;

import java.util.List;

/**
 * Um projeto mostrado na seção "Projetos".
 *
 * @param titulo       nome do projeto
 * @param descricao    uma ou duas frases sobre o que ele faz
 * @param destaques    pontos fortes, mostrados em lista
 * @param tecnologias  tecnologias usadas
 * @param tipo         cliente, pessoal ou acadêmico
 * @param corInicial   primeira cor do degradê da capa (ex.: "#8B5CF6")
 * @param corFinal     segunda cor do degradê da capa
 * @param demo         link para ver funcionando (vazio esconde)
 * @param codigo       link do código no GitHub (vazio esconde)
 */
public record Projeto(
        String titulo,
        String descricao,
        List<String> destaques,
        List<String> tecnologias,
        Tipo tipo,
        String corInicial,
        String corFinal,
        String demo,
        String codigo) {

    public Projeto {
        destaques = List.copyOf(destaques);
        tecnologias = List.copyOf(tecnologias);
    }

    public boolean temDemo() {
        return demo != null && !demo.isBlank();
    }

    public boolean temCodigo() {
        return codigo != null && !codigo.isBlank();
    }
}
