import { useState } from 'react';
import { Link } from 'react-router-dom';
import { api, errorText } from '../services/api';
import Manager from '../components/Manager';

const tabs = {
  Projects: { path: '/projects', label: 'title', fields: ['title', 'description', 'technologies', 'imageUrl', 'githubUrl', 'liveUrl'] },
  Skills: { path: '/skills', label: 'name', fields: ['name', 'category'] },
  Education: { path: '/education', label: 'title', fields: ['type', 'title', 'institution', 'period', 'score'] },
  Messages: { path: '/contact', label: 'subject' },
};

export default function Admin() {
  const [logged, setLogged] = useState(false);
  const [tab, setTab] = useState('Projects');
  const [error, setError] = useState('');

  async function login(e) {
    e.preventDefault();
    const { username, password } = Object.fromEntries(new FormData(e.target));
    api.defaults.auth = { username, password }; // kept in memory only
    try { await api.get('/admin/me'); setLogged(true); setError(''); }
    catch (err) { delete api.defaults.auth; setError(errorText(err)); }
  }
  const logout = () => { delete api.defaults.auth; setLogged(false); };

  return (
    <main className="container py-5">
      <Link to="/">Back to portfolio</Link>
      <h1 className="my-3">Admin dashboard</h1>
      {!logged ? (
        <form onSubmit={login} className="panel">
          <input className="form-control mb-2" name="username" placeholder="Username" aria-label="Username" required />
          <input className="form-control mb-3" name="password" type="password" placeholder="Password" aria-label="Password" required />
          <button className="btn btn-accent">Log in</button>
          {error && <div className="alert alert-danger mt-3 mb-0">{error}</div>}
        </form>
      ) : (
        <>
          <div className="d-flex flex-wrap gap-2 mb-4">
            {Object.keys(tabs).map((t) => <button key={t} className={`btn ${t === tab ? 'btn-accent' : 'btn-outline-light'}`} onClick={() => setTab(t)}>{t}</button>)}
            <button className="btn btn-link ms-auto" onClick={logout}>Log out</button>
          </div>
          <Manager key={tab} {...tabs[tab]} />
        </>
      )}
    </main>
  );
}
