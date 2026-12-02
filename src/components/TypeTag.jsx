const labels = {
  cliente: 'Cliente real',
  pessoal: 'Projeto pessoal',
  academico: 'Acadêmico',
  profissional: 'Profissional',
}

/** Etiqueta que indica o tipo do item (cliente, pessoal, acadêmico, profissional). */
export default function TypeTag({ type, className = '' }) {
  if (!labels[type]) return null
  return <span className={`type-tag type-tag--${type} ${className}`}>{labels[type]}</span>
}
