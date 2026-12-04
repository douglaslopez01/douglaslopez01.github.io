package io.github.douglaslopez01.portfolio.modelo;

/**
 * Tipo de um projeto ou de um item da trajetória.
 * Aparece no site como uma etiqueta colorida.
 */
public enum Tipo {

    CLIENTE("Cliente real", "cliente"),
    PESSOAL("Projeto pessoal", "pessoal"),
    ACADEMICO("Acadêmico", "academico"),
    PROFISSIONAL("Profissional", "profissional");

    private final String rotulo;
    private final String classeCss;

    Tipo(String rotulo, String classeCss) {
        this.rotulo = rotulo;
        this.classeCss = classeCss;
    }

    /** Texto mostrado na etiqueta. */
    public String rotulo() {
        return rotulo;
    }

    /** Sufixo da classe CSS que define a cor da etiqueta. */
    public String classeCss() {
        return classeCss;
    }
}
