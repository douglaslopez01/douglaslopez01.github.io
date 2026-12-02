// ============================================================
//  Edite este arquivo para personalizar o seu portfólio.
//  Todo o conteúdo do site vem daqui.
// ============================================================

export const profile = {
  name: 'Douglas',
  fullName: 'Douglas Assad',
  roles: ['Desenvolvedor Júnior Full Stack', 'Back-end com Java & Spring Boot', 'Desenvolvedor Freelancer'],
  tagline:
    'Apaixonado por Java e back-end. Já entreguei um sistema que está em uso por um cliente real e sigo construindo projetos que resolvem problemas de verdade.',
  location: 'Corumbá - MS',
  email: 'douglaslopez849@gmail.com',
  available: true,
  availableText: 'Aberto a vagas júnior · de preferência home office',
  cvUrl: '', // coloque o link do currículo aqui para mostrar o botão "Baixar currículo"
  socials: {
    github: 'https://github.com/douglaslopez01',
    linkedin: 'https://www.linkedin.com/in/douglas-arguello',
    instagram: '', // deixe vazio para esconder
  },
}

export const about = {
  paragraphs: [
    'Sou técnico em Informática para Internet pelo IFMS e cursei parte da graduação em Sistemas de Informação na UFMS. Na vida acadêmica tive contato com Java, C# com .NET, Python e JavaScript — e foi no Java que me encontrei.',
    'Hoje atuo como desenvolvedor freelancer: desenvolvi e entreguei um sistema de gestão para uma oficina mecânica, que está em uso no dia a dia do cliente. Antes da programação, trabalhei com estoque e logística (inclusive liderando equipe), o que me deu visão de negócio para entender o problema antes de escrever o código.',
  ],
  stats: [
    { value: '1', label: 'Sistema entregue e em uso por cliente' },
    { value: '114', label: 'Testes automatizados em um só projeto' },
    { value: '3', label: 'Projetos completos do zero ao uso' },
  ],
}

export const skills = [
  {
    group: 'Back-end (foco)',
    items: ['Java', 'Spring Boot', 'Spring Security', 'JPA / Hibernate', 'APIs REST', 'Node.js', 'Fastify'],
  },
  {
    group: 'Front-end & Mobile',
    items: ['TypeScript', 'JavaScript', 'React', 'HTML & CSS', 'Thymeleaf', 'Android nativo (Java)'],
  },
  {
    group: 'Banco de dados & Testes',
    items: ['SQL', 'SQLite', 'H2', 'Room', 'JUnit', 'Vitest'],
  },
  {
    group: 'Ferramentas & Graduação',
    items: ['Git & GitHub', 'Gradle', 'Linux (Ubuntu)', 'Android Studio', 'C# / .NET', 'Python'],
  },
]

// type: 'cliente' (feito para um cliente), 'pessoal' ou 'academico'
// demo / repo: deixe vazio ('') para esconder o link
export const projects = [
  {
    title: 'Sistema de Gestão para Oficina',
    description:
      'Sistema completo desenvolvido para um cliente e em uso diário numa oficina de motos.',
    highlights: [
      'Estoque de peças, ordens de serviço, clientes, caixa (Pix e dinheiro) e contas a pagar',
      'Login com perfis e permissões, senhas com hash e bloqueio após tentativas erradas',
      'Instalador para Windows, backup automático e 114 testes automatizados',
    ],
    tags: ['TypeScript', 'React', 'Node.js', 'Fastify', 'SQLite', 'Vitest'],
    type: 'cliente',
    gradient: ['#F97316', '#8B5CF6'],
    demo: '',
    repo: '',
  },
  {
    title: 'Sentinela — Monitor de Vagas',
    description:
      'Monitora vagas de emprego em várias fontes (Gupy, LinkedIn, Sólides, GitHub) e avisa quando surge vaga nova.',
    highlights: [
      'Versão web em Spring Boot com login (Spring Security), JPA e busca automática agendada',
      'App Android nativo em Java com notificações, Room e WorkManager',
      'Lê prints de vagas de grupos do WhatsApp com OCR, direto no celular',
    ],
    tags: ['Java', 'Spring Boot', 'Spring Security', 'JPA', 'Android'],
    type: 'pessoal',
    gradient: ['#8B5CF6', '#22D3EE'],
    demo: '',
    repo: 'https://github.com/douglaslopez01',
  },
  {
    title: 'Tempo de Ouro — Vitrine de Joias',
    description:
      'Site para relojoaria com catálogo, descontos e sacola que envia o pedido pronto pelo WhatsApp.',
    highlights: [
      'Ofertas relâmpago com contagem regressiva, preço no Pix e parcelamento',
      'Feito para o celular e instalável como app (PWA)',
      'Segurança: CSP rígida, proteção contra XSS e contra adulteração de preços',
    ],
    tags: ['HTML', 'CSS', 'JavaScript', 'PWA'],
    type: 'pessoal',
    gradient: ['#FBBF24', '#F472B6'],
    demo: '',
    repo: '',
  },
]

// type: 'profissional' ou 'academico' — aparece como etiqueta na linha do tempo
export const experience = [
  {
    period: '2026 — Atual',
    title: 'Desenvolvedor Freelancer',
    place: 'Autônomo',
    type: 'profissional',
    description:
      'Desenvolvimento de sistemas sob demanda. Primeiro projeto entregue: sistema de gestão para oficina mecânica, hoje em uso pelo cliente.',
  },
  {
    period: '2024 — 2025',
    title: 'Líder de Estoque',
    place: 'Magazine Luiza',
    type: 'profissional',
    description:
      'Liderança da equipe de estoque e organização das rotinas de recebimento e expedição — experiência que hoje me ajuda a entender os processos de quem usa os sistemas.',
  },
  {
    period: '2021 — trancado',
    title: 'Bacharelado em Sistemas de Informação',
    place: 'UFMS — Campus do Pantanal (CPAN)',
    type: 'academico',
    description:
      'Programação orientada a objetos, estruturas de dados, banco de dados e engenharia de software, com projetos em Java, C#/.NET e Python.',
  },
  {
    period: '2012 — 2014',
    title: 'Técnico em Informática para Internet',
    place: 'Instituto Federal de Mato Grosso do Sul (IFMS)',
    type: 'academico',
    description:
      'Base em lógica de programação, desenvolvimento web (HTML, CSS, JavaScript) e banco de dados.',
  },
]
