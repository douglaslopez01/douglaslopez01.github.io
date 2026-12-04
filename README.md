# Portfólio — Douglas Assad

Meu portfólio pessoal: **https://douglaslopez01.github.io**

Desenvolvedor Java júnior com foco em back-end: APIs REST com Spring Boot.
Até o portfólio é feito em Java. 🙂

## Como funciona

Este projeto é um **gerador de site estático em Java**:

1. O conteúdo (perfil, projetos, habilidades, trajetória e cursos) fica em **records Java**, na classe
   [`Conteudo`](src/main/java/io/github/douglaslopez01/portfolio/conteudo/Conteudo.java).
2. O [`GeradorSite`](src/main/java/io/github/douglaslopez01/portfolio/GeradorSite.java) preenche o template
   **Thymeleaf** [`index.html`](src/main/resources/templates/index.html) e grava o HTML final com o CSS e o
   JavaScript em `target/site`.
3. Testes **JUnit** conferem o conteúdo (ex.: todo projeto tem título e tecnologias, links em HTTPS) e o HTML gerado
   (todas as seções presentes, nenhum resto do template).
4. A cada `git push`, o **GitHub Actions** roda os testes, gera o site e publica no GitHub Pages.

O resultado é um site estático: rápido, gratuito e sem servidor para manter.

## Tecnologias

Java 21 · Maven · Thymeleaf · JUnit 5 · HTML · CSS · JavaScript (só para as animações no navegador) · GitHub Actions

## Estrutura

```
src/main/java/.../portfolio
├── GeradorSite.java        # gera o site
├── conteudo/Conteudo.java  # ✏️ todo o texto do site
└── modelo/                 # records: Perfil, Projeto, Experiencia, Curso...
src/main/resources
├── templates/index.html    # template Thymeleaf
└── static/                 # CSS, JavaScript e ícone
src/test/java/...           # testes JUnit
```

## Rodar no computador

Precisa de um JDK 21 ou mais novo (variável `JAVA_HOME` configurada).

```bash
./mvnw package                                   # testa e gera o site em target/site
jwebserver -d "$(pwd)/target/site" -p 8080       # servidor que já vem no JDK
```

Abra http://localhost:8080

No Windows, use `mvnw.cmd package`.
