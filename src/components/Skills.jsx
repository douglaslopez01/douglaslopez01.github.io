import { skills } from '../data'
import SectionTitle from './SectionTitle'

export default function Skills() {
  return (
    <section id="habilidades" className="section section--alt">
      <div className="container">
        <SectionTitle
          eyebrow="Habilidades"
          title="Minha caixa de ferramentas"
          subtitle="Java e back-end são meu foco, com a bagagem de outras linguagens que usei na graduação."
        />

        <div className="skills">
          {skills.map((s, i) => (
            <div key={s.group} className="card skill-card reveal" style={{ '--d': `${i * 120}ms` }}>
              <h3>{s.group}</h3>
              <ul className="chips">
                {s.items.map((item) => (
                  <li key={item} className="chip">
                    {item}
                  </li>
                ))}
              </ul>
            </div>
          ))}
        </div>
      </div>
    </section>
  )
}
