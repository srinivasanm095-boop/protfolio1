import { useCallback, useEffect, useState } from 'react';
import { api, errorText } from '../services/api';

export default function useFetch(path) {
  const [state, setState] = useState({ data: [], loading: true, error: '' });
  const reload = useCallback(() => api.get(path)
    .then((r) => setState({ data: r.data, loading: false, error: '' }))
    .catch((e) => setState({ data: [], loading: false, error: errorText(e) })), [path]);
  useEffect(() => { reload(); }, [reload]);
  return { ...state, reload };
}
