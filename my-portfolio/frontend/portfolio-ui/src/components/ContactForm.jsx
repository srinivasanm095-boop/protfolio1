import { useState } from 'react';
import { api, errorText } from '../services/api';

const empty = { name: '', email: '', subject: '', message: '' };
const limits = { name: 100, email: 150, subject: 150, message: 3000 };

export default function ContactForm() {
  const [form, setForm] = useState(empty);
  const [status, setStatus] = useState({});
  const [busy, setBusy] = useState(false);
  async function submit(e) {
    e.preventDefault();
    setBusy(true); setStatus({});
    try {
      const { data } = await api.post('/contact', form);
      setStatus({ type: 'success', text: data.message }); setForm(empty);
    } catch (err) { setStatus({ type: 'danger', text: errorText(err) }); }
    setBusy(false);
  }
  return (
    <form onSubmit={submit} className="panel">
      {Object.keys(empty).map((key) => {
        const Tag = key === 'message' ? 'textarea' : 'input';
        return (
          <label key={key} className="d-block mb-3 text-capitalize">{key}
            <Tag className="form-control mt-1" type={key === 'email' ? 'email' : 'text'} rows="5" required maxLength={limits[key]}
              value={form[key]} onChange={(e) => setForm({ ...form, [key]: e.target.value })} />
          </label>
        );
      })}
      <button className="btn btn-accent" disabled={busy}>{busy ? 'Sending…' : 'Send message'}</button>
      {status.text && <div className={`alert alert-${status.type} mt-3 mb-0`}>{status.text}</div>}
    </form>
  );
}
