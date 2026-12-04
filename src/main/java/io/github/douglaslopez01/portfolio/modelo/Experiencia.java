package io.github.douglaslopez01.portfolio.modelo;

/**
 * Um item da linha do tempo (trabalho ou formação).
 *
 * @param periodo   ex.: "2024 — 2025"
 * @param titulo    cargo ou curso
 * @param local     empresa ou instituição
 * @param tipo      profissional ou acadêmico
 * @param descricao o que fiz ou aprendi
 */
public record Experiencia(String periodo, String titulo, String local, Tipo tipo, String descricao) {
}
