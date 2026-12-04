package io.github.douglaslopez01.portfolio.modelo;

import java.util.List;

/**
 * Um card da seção de habilidades.
 *
 * @param titulo        nome do grupo (ex.: "Back-end")
 * @param emAprendizado {@code true} para tecnologias que ainda estou estudando;
 *                      o card ganha um visual diferente
 * @param itens         tecnologias do grupo
 */
public record GrupoHabilidades(String titulo, boolean emAprendizado, List<String> itens) {

    public GrupoHabilidades {
        itens = List.copyOf(itens);
    }

    /** Grupo de tecnologias que eu já uso. */
    public static GrupoHabilidades de(String titulo, String... itens) {
        return new GrupoHabilidades(titulo, false, List.of(itens));
    }

    /** Grupo de tecnologias que estou aprendendo. */
    public static GrupoHabilidades aprendendo(String titulo, String... itens) {
        return new GrupoHabilidades(titulo, true, List.of(itens));
    }
}
