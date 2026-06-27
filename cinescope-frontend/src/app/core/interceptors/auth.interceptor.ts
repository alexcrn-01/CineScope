import { HttpInterceptorFn } from '@angular/common/http';

// Ajoute automatiquement le header Authorization sur toutes les requetes sortantes si un token est present.
export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = localStorage.getItem('cs_token');
  if (token) {
    req = req.clone({ setHeaders: { Authorization: `Bearer ${token}` } });
  }
  return next(req);
};
