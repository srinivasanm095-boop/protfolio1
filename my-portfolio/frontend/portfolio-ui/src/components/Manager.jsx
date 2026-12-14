import { useState } from 'react';
import useFetch from '../hooks/useFetch';
import { api, errorText } from '../services/api';

/** List, add, edit and delete for one resource. Without `fields` it is view and delete only. */
export default function Manager({ path, fields, label }) {
  const { data, loading, error, reload } = useFetch(path);
  const blank = Object.fromEntries((fields || []).map((f) => [f, f === 'type' ? 'EDUCATION' : '']));
  const [form, setForm] = useState(blank);
  const [id, setId] = useState(null);
  const [problem, setProblem] = useState('');

  async function run(action) {
    try { await action(); setProblem(''); await reload(); }
    catch (e) { setProblem(errorText(e)); }
  }
  const reset = () => { setId(null); setForm(blank); };
  const save = (e) => {
    e.preventDefault();
    run(async () => { await (id ? api.put(`${path}/${id}`, form) : api.post(path, form)); reset(); });
  };
  const remove = (item) => window.confirm('Delete this item?') && run(() => api.delete(`${path}/${item.id}`));

  return (
    <>
      {(error || problem) && <div className="alert alert-danger">{error || problem}</div>}
      {fields && (
        <form onSubmit={save} className="panel mb-4">
          {fields.map((f) => (
            <label key={f} className="d-block mb-2">{f}
              {f === 'type' ? (
                <select className="form-select" value={form[f]} onChange={(e) => setForm({ ...form, [f]: e.target.value })}>
                  <option>EDUCATION</option><option>EXPERIENCE</option>
                </select>
              ) : (
                <input className="form-control" value={form[f] || ''} onChange={(e) => setForm({ ...form, [f]: e.target.value })} />
              )}
            </label>
          ))}
          <button className="btn btn-accent me-2">{id ? 'Save changes' : 'Add'}</button>
          {id && <button type="button" className="btn btn-outline-light" onClick={reset}>Cancel</button>}
        </form>
      )}
      {loading && <div className="spinner-border" role="status" aria-label="Loading" />}
      {!loading && data.length === 0 && <p>Nothing here yet.</p>}
      {data.map((item) => (
        <div key={item.id} className="panel mb-2">
          <strong>{item[label]}</strong>
          {!fields && <><p className="mb-1">{item.name}, <a href={`mailto:${item.email}`}>{item.email}</a></p><p className="pre">{item.message}</p></>}
          <div className="mt-2 d-flex gap-2">
            {fields && <button className="btn btn-sm btn-outline-light" onClick={() => { setId(item.id); setForm({ ...blank, ...item }); window.scrollTo(0, 0); }}>Edit</button>}
            <button className="btn btn-sm btn-outline-danger" onClick={() => remove(item)}>Delete</button>
          </div>
        </div>
      ))}
    </>
  );
}
