import { projects } from '../data'
import { ArrowIcon, GithubIcon } from '../icons'
import SectionTitle from './SectionTitle'
import TypeTag from './TypeTag'

export default function Projects() {
  return (
    <section id="projetos" className="section">
      <div className="container">
        <SectionTitle
          eyebrow="Portfólio"
          title="Projetos que construí"
          subtitle="Do sistema entregue para um cliente aos projetos pessoais em Java: trabalhos reais, do zero ao uso."
        />

        <div className="projects">
          {projects.map((p, i) => (
            <article
              key={p.title}
              className="card project reveal"
              style={{ '--d': `${i * 120}ms`, '--g1': p.gradient[0], '--g2': p.gradient[1] }}
            >
              <div className="project__cover">
                <span className="project__index">0{i + 1}</span>
                <TypeTag type={p.type} className="project__type" />
                <div className="project__mock">
                  <i />
                  <i />
                  <i />
                </div>
              </div>

              <div className="project__body">
                <h3>{p.title}</h3>
                <p>{p.description}</p>
                {p.highlights?.length > 0 && (
                  <ul className="project__highlights">
                    {p.highlights.map((h) => (
                      <li key={h}>{h}</li>
                    ))}
                  </ul>
                )}
                <ul className="chips chips--small">
                  {p.tags.map((t) => (
                    <li key={t} className="chip">
                      {t}
                    </li>
                  ))}
                </ul>
                {(p.demo || p.repo) && (
                  <div className="project__links">
                    {p.demo && (
                      <a href={p.demo} target="_blank" rel="noreferrer">
                        Ver demo <ArrowIcon width={16} height={16} />
                      </a>
                    )}
                    {p.repo && (
                      <a href={p.repo} target="_blank" rel="noreferrer">
                        <GithubIcon width={16} height={16} /> Código
                      </a>
                    )}
                  </div>
                )}
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  )
}
