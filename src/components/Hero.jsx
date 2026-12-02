import { profile } from '../data'
import { useTyping } from '../hooks'
import { GithubIcon, InstagramIcon, LinkedinIcon, PinIcon } from '../icons'

export default function Hero() {
  const role = useTyping(profile.roles)

  return (
    <section id="inicio" className="hero">
      <div className="hero__blob hero__blob--1" aria-hidden />
      <div className="hero__blob hero__blob--2" aria-hidden />

      <div className="container hero__inner">
        <div className="hero__content">
          {profile.available && (
            <span className="badge">
              <span className="badge__pulse" /> {profile.availableText}
            </span>
          )}

          <h1 className="hero__title">
            Olá, eu sou <span className="gradient-text">{profile.name}</span>
          </h1>

          <p className="hero__role">
            <span>{role}</span>
            <span className="caret" aria-hidden />
          </p>

          <p className="hero__tagline">{profile.tagline}</p>

          <div className="hero__cta">
            <a href="#projetos" className="btn btn--primary">
              Ver projetos
            </a>
            <a href="#contato" className="btn btn--ghost">
              Fale comigo
            </a>
          </div>

          <div className="hero__meta">
            <span className="hero__location">
              <PinIcon width={16} height={16} /> {profile.location}
            </span>
            <div className="socials">
              {[
                { href: profile.socials.github, label: 'GitHub', Icon: GithubIcon },
                { href: profile.socials.linkedin, label: 'LinkedIn', Icon: LinkedinIcon },
                { href: profile.socials.instagram, label: 'Instagram', Icon: InstagramIcon },
              ]
                .filter((s) => s.href)
                .map(({ href, label, Icon }) => (
                  <a key={label} href={href} target="_blank" rel="noreferrer" aria-label={label}>
                    <Icon />
                  </a>
                ))}
            </div>
          </div>
        </div>

        <div className="hero__visual" aria-hidden>
          <div className="avatar">
            <div className="avatar__ring" />
            <div className="avatar__inner">
              <span>{profile.name.charAt(0)}</span>
            </div>
          </div>

          <div className="code-card">
            <div className="code-card__bar">
              <i /> <i /> <i />
            </div>
            <pre>
              <code>
                <span className="t-num">@RestController</span>
                {'\n'}<span className="t-key">public class</span> <span className="t-var">{profile.name}</span> {'{'}
                {'\n'}  <span className="t-key">String</span> foco = <span className="t-str">"APIs REST"</span>;
                {'\n'}  <span className="t-key">String</span> stack = <span className="t-str">"Java"</span>;
                {'\n'}  <span className="t-key">int</span> cafe = <span className="t-var">MAX_VALUE</span>;
                {'\n'}{'}'}
              </code>
            </pre>
          </div>
        </div>
      </div>

      <a href="#sobre" className="scroll-hint" aria-label="Rolar para baixo">
        <span />
      </a>
    </section>
  )
}
