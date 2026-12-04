package io.github.douglaslopez01.portfolio.modelo;

import java.util.List;

/**
 * Dados pessoais e de contato mostrados no topo do site.
 *
 * @param nome           nome curto, usado no logo e no título
 * @param nomeCompleto   nome completo, usado no rodapé e no título da aba
 * @param cargos         frases que se alternam com o efeito de digitação
 * @param resumo         texto curto abaixo do nome
 * @param cidade         cidade e estado
 * @param email          e-mail de contato
 * @param disponibilidade texto do selo "disponível" (vazio esconde o selo)
 * @param curriculoUrl   link do currículo (vazio esconde o botão)
 * @param github         link do GitHub
 * @param linkedin       link do LinkedIn
 */
public record Perfil(
        String nome,
        String nomeCompleto,
        List<String> cargos,
        String resumo,
        String cidade,
        String email,
        String disponibilidade,
        String curriculoUrl,
        String github,
        String linkedin) {

    public Perfil {
        cargos = List.copyOf(cargos);
    }

    /** Primeira letra do nome, usada no avatar. */
    public String inicial() {
        return nome.substring(0, 1).toUpperCase();
    }

    public boolean temCurriculo() {
        return curriculoUrl != null && !curriculoUrl.isBlank();
    }

    public boolean disponivel() {
        return disponibilidade != null && !disponibilidade.isBlank();
    }
}
