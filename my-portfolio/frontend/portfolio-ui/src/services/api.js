import axios from 'axios';
export const api = axios.create({ baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api', timeout: 60000 });
export const errorText = (e) => e.response?.data?.detail
  || (e.response?.status === 401 ? 'Wrong username or password.' : 'Could not reach the server. Please try again.');
