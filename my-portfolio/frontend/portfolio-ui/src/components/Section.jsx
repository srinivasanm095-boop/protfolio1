export default function Section({ id, title, state, children }) {
  return (
    <section id={id} className="container py-5">
      <h2 className="mb-4">{title}</h2>
      {state?.loading && <div className="spinner-border" role="status" aria-label="Loading" />}
      {state?.error && <div className="alert alert-danger">{state.error}</div>}
      {children}
    </section>
  );
}
