package io.github.douglaslopez01.portfolio.conteudo;

import static io.github.douglaslopez01.portfolio.modelo.GrupoHabilidades.aprendendo;
import static io.github.douglaslopez01.portfolio.modelo.GrupoHabilidades.de;

import io.github.douglaslopez01.portfolio.modelo.Curso;
import io.github.douglaslopez01.portfolio.modelo.Estatistica;
import io.github.douglaslopez01.portfolio.modelo.Experiencia;
import io.github.douglaslopez01.portfolio.modelo.GrupoHabilidades;
import io.github.douglaslopez01.portfolio.modelo.Perfil;
import io.github.douglaslopez01.portfolio.modelo.Portfolio;
import io.github.douglaslopez01.portfolio.modelo.Projeto;
import io.github.douglaslopez01.portfolio.modelo.Tipo;
import java.util.List;

/**
 * ============================================================
 *  EDITE ESTE ARQUIVO PARA ATUALIZAR O PORTFÓLIO.
 *  Todo o texto do site vem daqui. Depois de editar, rode
 *  "mvnw package" e o site novo aparece em target/site.
 * ============================================================
 */
public final class Conteudo {

    private Conteudo() {
    }

    public static Portfolio carregar() {
        return new Portfolio(perfil(), sobre(), estatisticas(), habilidades(), projetos(), trajetoria(), cursos());
    }

    static Perfil perfil() {
        return new Perfil(
                "Douglas",
                "Douglas Assad",
                List.of("Desenvolvedor Java Júnior", "APIs REST com Spring Boot", "Desenvolvedor Freelancer"),
                "Desenvolvedor Java focado em back-end: crio APIs REST com Spring Boot e já entreguei um sistema "
                        + "que está em uso por um cliente real.",
                "Corumbá - MS",
                "douglaslopez849@gmail.com",
                "Aberto a vagas júnior · de preferência home office",
                "", // link do currículo; vazio esconde o botão "Baixar currículo"
                "https://github.com/douglaslopez01",
                "https://www.linkedin.com/in/douglas-arguello");
    }

    static List<String> sobre() {
        return List.of(
                "Sou técnico em Informática para Internet pelo IFMS e estou cursando Sistemas de Informação na UFMS. "
                        + "Na vida acadêmica tive contato com Java, C# com .NET, Python e JavaScript — e foi no Java "
                        + "que me encontrei.",
                "Meu foco é o back-end: APIs REST com Spring Boot, segurança com Spring Security e persistência com "
                        + "JPA. Venho me aprofundando com cursos de Java, Spring Boot e microsserviços, e coloco tudo "
                        + "em prática em projetos como o Sentinela.",
                "Como freelancer, desenvolvi e entreguei um sistema de gestão para uma oficina mecânica, hoje em uso "
                        + "pelo cliente. Antes da programação, trabalhei com estoque e logística — inclusive liderando "
                        + "equipe —, o que me ajuda a entender o problema antes de escrever o código.");
    }

    static List<Estatistica> estatisticas() {
        return List.of(
                new Estatistica("1", "Sistema entregue e em uso por cliente"),
                new Estatistica("29", "Testes JUnit no Sentinela"),
                new Estatistica("6", "Cursos complementares"));
    }

    static List<GrupoHabilidades> habilidades() {
        return List.of(
                de("Java", "Java 21", "Orientação a objetos", "Coleções", "Streams", "Records"),
                de("Back-end (foco)", "Spring Boot", "Spring Security", "Spring Data JPA / Hibernate", "APIs REST"),
                de("Banco de dados & Testes", "PostgreSQL", "MongoDB", "JUnit"),
                de("Ferramentas & Graduação", "Git & GitHub", "Maven", "HTML & CSS", "C# / .NET"),
                aprendendo("Em aprendizado", "JavaScript", "TypeScript", "Node.js", "React"));
    }

    static List<Projeto> projetos() {
        return List.of(
                new Projeto(
                        "Sentinela — Monitor de Vagas",
                        "Sistema em Java que monitora vagas de emprego em várias fontes (Gupy, LinkedIn, Sólides, "
                                + "GitHub) e avisa quando surgem vagas novas.",
                        List.of(
                                "Projeto Maven multimódulo em Java 21: núcleo em Java puro, site em Spring Boot e app "
                                        + "Android que reaproveita o mesmo núcleo",
                                "Site com Spring Security, Spring Data JPA, banco H2 e busca automática agendada",
                                "Lê vagas enviadas como print de grupos de WhatsApp usando OCR",
                                "29 testes automatizados com JUnit e verificação de vulnerabilidades nas bibliotecas"),
                        List.of("Java 21", "Spring Boot", "Spring Security", "Spring Data JPA", "Maven", "JUnit",
                                "Android"),
                        Tipo.PESSOAL, "#8B5CF6", "#22D3EE",
                        "", "https://github.com/douglaslopez01"),
                new Projeto(
                        "Sistema de Gestão para Oficina",
                        "Sistema completo desenvolvido para um cliente e em uso diário numa oficina de motos.",
                        List.of(
                                "Estoque de peças, ordens de serviço, clientes, caixa e contas a pagar",
                                "Login com perfis e permissões, senhas com hash e bloqueio após tentativas erradas",
                                "Instalador para Windows, backup automático e 114 testes automatizados"),
                        List.of("TypeScript", "React", "Node.js", "Fastify", "SQLite"),
                        Tipo.CLIENTE, "#F97316", "#8B5CF6",
                        "", ""),
                new Projeto(
                        "Tempo de Ouro — Vitrine de Joias",
                        "Site para relojoaria com catálogo, descontos e sacola que envia o pedido pronto pelo WhatsApp.",
                        List.of(
                                "Ofertas relâmpago com contagem regressiva, preço no Pix e parcelamento",
                                "Feito para o celular e instalável como app (PWA)",
                                "Proteção contra XSS e contra adulteração de preços"),
                        List.of("HTML", "CSS", "JavaScript", "PWA"),
                        Tipo.PESSOAL, "#FBBF24", "#F472B6",
                        "", ""));
    }

    static List<Experiencia> trajetoria() {
        return List.of(
                new Experiencia("2026 — Atual", "Desenvolvedor Freelancer", "Autônomo", Tipo.PROFISSIONAL,
                        "Desenvolvimento de sistemas sob demanda. Primeiro projeto entregue: sistema de gestão para "
                                + "oficina mecânica, hoje em uso pelo cliente."),
                new Experiencia("2024 — 2025", "Líder de Estoque", "Magazine Luiza", Tipo.PROFISSIONAL,
                        "Liderança da equipe de estoque e organização das rotinas de recebimento e expedição — "
                                + "experiência que hoje me ajuda a entender os processos de quem usa os sistemas."),
                new Experiencia("2021 — Em andamento", "Bacharelado em Sistemas de Informação",
                        "UFMS — Campus do Pantanal (CPAN)", Tipo.ACADEMICO,
                        "Programação orientada a objetos, estruturas de dados, banco de dados e engenharia de "
                                + "software, com projetos em Java, C#/.NET e Python."),
                new Experiencia("2012 — 2014", "Técnico em Informática para Internet",
                        "Instituto Federal de Mato Grosso do Sul (IFMS)", Tipo.ACADEMICO,
                        "Base em lógica de programação, desenvolvimento web (HTML, CSS, JavaScript) e banco de dados."));
    }

    static List<Curso> cursos() {
        return List.of(
                new Curso("Java COMPLETO: Programação Orientada a Objetos + Projetos", "Udemy", "Nelio Alves"),
                new Curso("Backend COMPLETO com Java: API RESTful e Microsserviços", "Udemy", "Weberson Rodrigues"),
                new Curso("Spring Boot 2026: REST APIs do 0 à AWS e GCP com Java e Docker", "Udemy", "Leandro Costa"),
                new Curso("Microsserviços e Mensageria com Spring Cloud e Docker", "Udemy", "Douglas Sousa"),
                new Curso("Algoritmos e Lógica de Programação: O Curso COMPLETO", "Udemy", "Nelio Alves"),
                new Curso("C# COMPLETO: Programação Orientada a Objetos + Projetos", "Udemy", "Nelio Alves"));
    }
}
