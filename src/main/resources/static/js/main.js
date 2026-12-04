// Comportamentos da página (JavaScript puro, sem bibliotecas).
// O HTML é todo gerado pelo Java; aqui ficam só as interações no navegador.
(function () {
  'use strict';

  var root = document.documentElement;

  // ---------- Tema claro / escuro ----------
  var themeBtn = document.getElementById('theme-toggle');
  function updateThemeLabel() {
    themeBtn.setAttribute(
      'aria-label',
      root.dataset.theme === 'dark' ? 'Ativar tema claro' : 'Ativar tema escuro'
    );
  }
  updateThemeLabel();
  themeBtn.addEventListener('click', function () {
    root.dataset.theme = root.dataset.theme === 'dark' ? 'light' : 'dark';
    localStorage.setItem('theme', root.dataset.theme);
    updateThemeLabel();
  });

  // ---------- Menu: fundo ao rolar ----------
  var nav = document.getElementById('nav');
  function onScroll() {
    nav.classList.toggle('nav--scrolled', window.scrollY > 20);
  }
  onScroll();
  window.addEventListener('scroll', onScroll, { passive: true });

  // ---------- Menu no celular ----------
  var menuBtn = document.getElementById('menu-toggle');
  var links = document.getElementById('nav-links');
  menuBtn.addEventListener('click', function () {
    var open = links.classList.toggle('is-open');
    menuBtn.setAttribute('aria-expanded', String(open));
  });
  links.addEventListener('click', function (e) {
    if (e.target.tagName === 'A') {
      links.classList.remove('is-open');
      menuBtn.setAttribute('aria-expanded', 'false');
    }
  });

  // ---------- Destaca no menu a seção visível ----------
  var navLinks = links.querySelectorAll('a');
  var sectionObserver = new IntersectionObserver(
    function (entries) {
      entries.forEach(function (entry) {
        if (!entry.isIntersecting) return;
        navLinks.forEach(function (a) {
          a.classList.toggle('is-active', a.getAttribute('href') === '#' + entry.target.id);
        });
      });
    },
    { rootMargin: '-45% 0px -50% 0px' }
  );
  document.querySelectorAll('main section[id]').forEach(function (s) {
    sectionObserver.observe(s);
  });

  // ---------- Animação ao rolar ----------
  var revealObserver = new IntersectionObserver(
    function (entries) {
      entries.forEach(function (entry) {
        if (entry.isIntersecting) {
          entry.target.classList.add('is-visible');
          revealObserver.unobserve(entry.target);
        }
      });
    },
    { threshold: 0.15 }
  );
  document.querySelectorAll('.reveal').forEach(function (el) {
    revealObserver.observe(el);
  });

  // ---------- Efeito de digitação dos cargos ----------
  var typing = document.getElementById('typing');
  var words = (typing.dataset.cargos || '').split('|').filter(Boolean);
  if (words.length > 1 && !matchMedia('(prefers-reduced-motion: reduce)').matches) {
    var index = 0;
    var text = words[0];
    var deleting = false; // começa mostrando o 1º cargo (já vem no HTML) e faz uma pausa
    (function tick() {
      var word = words[index % words.length];
      var delay = deleting ? 40 : 70;
      if (!deleting && text === word) {
        deleting = true;
        delay = 1600;
      } else if (deleting && text === '') {
        deleting = false;
        index++;
        delay = 250;
      } else {
        word = words[index % words.length];
        text = deleting ? text.slice(0, -1) : word.slice(0, text.length + 1);
      }
      typing.textContent = text;
      setTimeout(tick, delay);
    })();
  }

  // ---------- Formulário de contato (abre o app de e-mail) ----------
  var form = document.getElementById('contact-form');
  form.addEventListener('submit', function (e) {
    e.preventDefault();
    var data = new FormData(form);
    var nome = data.get('nome');
    var subject = encodeURIComponent('Contato pelo portfólio — ' + nome);
    var body = encodeURIComponent(data.get('mensagem') + '\n\n' + nome + ' (' + data.get('email') + ')');
    window.location.href = 'mailto:' + form.dataset.email + '?subject=' + subject + '&body=' + body;
  });

  // ---------- Ano atual no rodapé ----------
  document.getElementById('ano').textContent = new Date().getFullYear();
})();
