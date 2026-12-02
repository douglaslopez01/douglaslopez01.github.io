import { profile } from '../data'

export default function Footer() {
  return (
    <footer className="footer">
      <div className="container footer__inner">
        <p>
          © {new Date().getFullYear()} {profile.fullName}. Feito com React e muito café.
        </p>
        <a href="#inicio" className="footer__top">
          Voltar ao topo ↑
        </a>
      </div>
    </footer>
  )
}
