package io.github.douglaslopez01.portfolio.modelo;

/**
 * Curso complementar (ex.: Udemy).
 *
 * @param nome       nome do curso
 * @param plataforma onde foi feito
 * @param instrutor  quem ministrou (vazio se não quiser mostrar)
 */
public record Curso(String nome, String plataforma, String instrutor) {

    /** "Udemy · Nelio Alves", ou só a plataforma se não houver instrutor. */
    public String origem() {
        return instrutor == null || instrutor.isBlank() ? plataforma : plataforma + " · " + instrutor;
    }
}
