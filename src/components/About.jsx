import { about, profile } from '../data'
import { DownloadIcon } from '../icons'
import SectionTitle from './SectionTitle'

export default function About() {
  return (
    <section id="sobre" className="section">
      <div className="container">
        <SectionTitle eyebrow="Sobre mim" title="Um pouco da minha história" />

        <div className="about">
          <div className="about__text reveal">
            {about.paragraphs.map((p, i) => (
              <p key={i}>{p}</p>
            ))}
            {profile.cvUrl ? (
              <a href={profile.cvUrl} className="btn btn--primary" download>
                <DownloadIcon width={18} height={18} /> Baixar currículo
              </a>
            ) : (
              <a href="#contato" className="btn btn--primary">
                Vamos conversar
              </a>
            )}
          </div>

          <div className="about__stats">
            {about.stats.map((s, i) => (
              <div key={s.label} className="stat card reveal" style={{ '--d': `${i * 100}ms` }}>
                <strong className="gradient-text">{s.value}</strong>
                <span>{s.label}</span>
              </div>
            ))}
          </div>
        </div>
      </div>
    </section>
  )
}
