import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../services/auth.service';

// Protege les routes accessibles uniquement aux utilisateurs connectes.
// Redirige vers l'accueil plutot que vers /login : la connexion se fait depuis la navbar.
export const authGuard: CanActivateFn = () => {
  const auth = inject(AuthService);
  const router = inject(Router);

  if (auth.isLoggedIn()) {
    return true;
  }
  return router.createUrlTree(['/']);
};
