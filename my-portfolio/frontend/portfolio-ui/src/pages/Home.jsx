import { useState } from 'react';
import useFetch from '../hooks/useFetch';
import Section from '../components/Section';
import ContactForm from '../components/ContactForm';
import me from './profile';

const links = ['home', 'about', 'skills', 'projects', 'education', 'experience', 'contact'];

export default function Home() {
  const [open, setOpen] = useState(false);
  const projects = useFetch('/projects');
  const skills = useFetch('/skills');
  const education = useFetch('/education');
  const categories = [...new Set(skills.data.map((s) => s.category))];
  const entries = (type) => education.data.filter((e) => e.type === type).map((e) => (
    <div className="timeline" key={e.id}>
      <h3>{e.title}</h3>
      <p className="mb-0">{e.institution}</p>
      <small>{[e.period, e.score].filter(Boolean).join(', ')}</small>
    </div>
  ));
  return (
    <>
      <nav className="topbar">
        <strong>{me.name}</strong>
        <button className="btn btn-outline-light d-lg-none" onClick={() => setOpen(!open)} aria-expanded={open}>Menu</button>
        <div className={open ? 'links open' : 'links'}>
          {links.map((l) => <a key={l} href={`#${l}`} onClick={() => setOpen(false)}>{l}</a>)}
        </div>
      </nav>

      <header id="home" className="container hero">
        <div>
          <h1>Java Full Stack Developer</h1>
          <p className="lead">I’m {me.name}, a B.Tech Computer Science student building web applications with Java, Spring Boot and React.</p>
          <div className="d-flex flex-wrap gap-3">
            <a className="btn btn-accent" href="/resume.pdf" download="S_Padmanadhan_Resume.pdf">Download resume</a>
            <a className="btn btn-outline-light" href="#contact">Contact me</a>
          </div>
          <div className="d-flex gap-3 mt-3">
            <a href={me.linkedin} target="_blank" rel="noreferrer">LinkedIn</a>
            {me.github && <a href={me.github} target="_blank" rel="noreferrer">GitHub</a>}
            <a href={`mailto:${me.email}`}>Email</a>
          </div>
        </div>
        {me.photo ? <img className="avatar" src={me.photo} alt={me.name} /> : <div className="avatar" aria-hidden="true">SP</div>}
      </header>

      <Section id="about" title="About me">
        <div className="row g-4">
          {[
            ['Introduction', 'I am a 2nd-year CSE student from Chittoor, Andhra Pradesh, with a CGPA of 8.8.'],
            ['Career objective', 'To gain practical software development experience through an internship.'],
            ['Technical interests', 'Java full stack development, web technologies, data structures and algorithms, AI and ML.'],
            ['Strengths', 'Communication, teamwork, problem solving, time management and quick learning.'],
          ].map(([t, d]) => <div className="col-md-6" key={t}><h3>{t}</h3><p>{d}</p></div>)}
        </div>
      </Section>

      <Section id="skills" title="Technical skills" state={skills}>
        {categories.map((c) => (
          <div key={c} className="mb-3">
            <h3>{c}</h3>
            <div className="d-flex flex-wrap gap-2">
              {skills.data.filter((s) => s.category === c).map((s) => <span className="chip" key={s.id}>{s.name}</span>)}
            </div>
          </div>
        ))}
      </Section>

      <Section id="projects" title="Projects" state={projects}>
        <div className="row g-4">
          {projects.data.map((p) => (
            <div className="col-md-6 col-lg-4" key={p.id}>
              <article className="project">
                {p.imageUrl ? <img src={p.imageUrl} alt={`${p.title} screenshot`} /> : <div className="cover">{p.title}</div>}
                <div className="p-3">
                  <h3>{p.title}</h3>
                  <p>{p.description}</p>
                  <small>{p.technologies}</small>
                  <div className="d-flex gap-3 mt-2">
                    {p.githubUrl && <a href={p.githubUrl} target="_blank" rel="noreferrer">GitHub</a>}
                    {p.liveUrl && <a href={p.liveUrl} target="_blank" rel="noreferrer">Live site</a>}
                  </div>
                </div>
              </article>
            </div>
          ))}
        </div>
      </Section>

      <Section id="education" title="Education" state={education}>{entries('EDUCATION')}</Section>
      <Section id="experience" title="Training and certifications">{entries('EXPERIENCE')}</Section>
      <Section id="contact" title="Contact me"><ContactForm /></Section>
      <footer className="text-center py-4">© {new Date().getFullYear()} {me.name}</footer>
    </>
  );
}
