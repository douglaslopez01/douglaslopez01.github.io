import { experience } from '../data'
import SectionTitle from './SectionTitle'
import TypeTag from './TypeTag'

export default function Experience() {
  return (
    <section id="experiencia" className="section section--alt">
      <div className="container">
        <SectionTitle
          eyebrow="Trajetória"
          title="Formação & experiência"
          subtitle="Minha formação acadêmica e a experiência profissional que me trouxe até aqui."
        />

        <ol className="timeline">
          {experience.map((e, i) => (
            <li key={e.title} className="timeline__item reveal" style={{ '--d': `${i * 120}ms` }}>
              <span className={`timeline__dot timeline__dot--${e.type}`} />
              <div className="card timeline__card">
                <div className="timeline__top">
                  <span className="timeline__period">{e.period}</span>
                  <TypeTag type={e.type} />
                </div>
                <h3>{e.title}</h3>
                <span className="timeline__place">{e.place}</span>
                <p>{e.description}</p>
              </div>
            </li>
          ))}
        </ol>
      </div>
    </section>
  )
}
