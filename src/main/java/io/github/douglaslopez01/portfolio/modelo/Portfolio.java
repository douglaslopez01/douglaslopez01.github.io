package io.github.douglaslopez01.portfolio.modelo;

import java.util.List;

/**
 * Todo o conteúdo do site, reunido num só objeto que vai para o template.
 */
public record Portfolio(
        Perfil perfil,
        List<String> sobre,
        List<Estatistica> estatisticas,
        List<GrupoHabilidades> habilidades,
        List<Projeto> projetos,
        List<Experiencia> trajetoria,
        List<Curso> cursos) {

    public Portfolio {
        sobre = List.copyOf(sobre);
        estatisticas = List.copyOf(estatisticas);
        habilidades = List.copyOf(habilidades);
        projetos = List.copyOf(projetos);
        trajetoria = List.copyOf(trajetoria);
        cursos = List.copyOf(cursos);
    }
}
