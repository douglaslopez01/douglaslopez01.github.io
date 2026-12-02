import { useState } from 'react'
import { profile } from '../data'
import { GithubIcon, InstagramIcon, LinkedinIcon, MailIcon } from '../icons'
import SectionTitle from './SectionTitle'

export default function Contact() {
  const [form, setForm] = useState({ name: '', email: '', message: '' })

  const update = (e) => setForm({ ...form, [e.target.name]: e.target.value })

  // Abre o app de e-mail do visitante com a mensagem preenchida.
  const submit = (e) => {
    e.preventDefault()
    const subject = encodeURIComponent(`Contato pelo portfólio — ${form.name}`)
    const body = encodeURIComponent(`${form.message}\n\n${form.name} (${form.email})`)
    window.location.href = `mailto:${profile.email}?subject=${subject}&body=${body}`
  }

  const channels = [
    { icon: MailIcon, label: 'E-mail', value: profile.email, href: `mailto:${profile.email}` },
    { icon: LinkedinIcon, label: 'LinkedIn', value: 'Conecte-se comigo', href: profile.socials.linkedin },
    { icon: GithubIcon, label: 'GitHub', value: 'Veja meus códigos', href: profile.socials.github },
    { icon: InstagramIcon, label: 'Instagram', value: 'Me acompanhe', href: profile.socials.instagram },
  ].filter((c) => c.href)

  return (
    <section id="contato" className="section">
      <div className="container">
        <SectionTitle
          eyebrow="Contato"
          title="Vamos conversar?"
          subtitle="Tem uma vaga júnior, um projeto para desenvolver ou quer trocar ideia sobre tecnologia? Minha caixa de entrada está aberta."
        />

        <div className="contact">
          <ul className="contact__channels reveal">
            {channels.map(({ icon: Icon, label, value, href }) => (
              <li key={label}>
                <a href={href} target="_blank" rel="noreferrer" className="card channel">
                  <span className="channel__icon">
                    <Icon />
                  </span>
                  <span>
                    <strong>{label}</strong>
                    <small>{value}</small>
                  </span>
                </a>
              </li>
            ))}
          </ul>

          <form className="card contact__form reveal" onSubmit={submit} style={{ '--d': '120ms' }}>
            <label>
              Nome
              <input name="name" value={form.name} onChange={update} placeholder="Seu nome" required />
            </label>
            <label>
              E-mail
              <input
                name="email"
                type="email"
                value={form.email}
                onChange={update}
                placeholder="voce@email.com"
                required
              />
            </label>
            <label>
              Mensagem
              <textarea
                name="message"
                rows="5"
                value={form.message}
                onChange={update}
                placeholder="Conte um pouco sobre o seu projeto..."
                required
              />
            </label>
            <button type="submit" className="btn btn--primary btn--full">
              Enviar mensagem
            </button>
          </form>
        </div>
      </div>
    </section>
  )
}
