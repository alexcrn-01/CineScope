import { Injectable, signal, computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap, map } from 'rxjs';
import { UserProfile } from '../models/user.model';

interface AuthResponse {
  token: string;
}

interface MfaPendingResponse {
  mfaPending: true;
}

@Injectable({ providedIn: 'root' })
export class AuthService {
  private readonly TOKEN_KEY = 'cs_token';

  currentUser = signal<UserProfile | null>(null);
  isLoggedIn = computed(() => !!this.currentUser());
  isAdmin = computed(() => this.currentUser()?.roleUser === 'ADMIN');

  constructor(private http: HttpClient) {
    // Si un token existe en localStorage, on recharge le profil pour restaurer la session apres un rechargement.
    if (this.getToken()) {
      this.loadMe().subscribe({
        error: () => this.logout()
      });
    }
  }

  // Retourne { mfaPending: true } si l'utilisateur a un schema, { mfaPending: false } + token sinon.
  login(email: string, password: string): Observable<{ mfaPending: boolean }> {
    return this.http.post<AuthResponse | MfaPendingResponse>(
      '/api/auth/login',
      { emailUser: email, passwordUser: password }
    ).pipe(
      tap(res => {
        // 'token' in res distingue les deux types de reponse sans avoir a tester mfaPending.
        if ('token' in res) {
          localStorage.setItem(this.TOKEN_KEY, res.token);
          this.loadMe().subscribe();
        }
      }),
      map(res => ({ mfaPending: 'mfaPending' in res }))
    );
  }

  verifyPattern(email: string, pattern: string): Observable<void> {
    return this.http.post<AuthResponse>('/api/auth/verify-pattern', {
      emailUser: email,
      pattern
    }).pipe(
      tap(res => localStorage.setItem(this.TOKEN_KEY, res.token)),
      tap(() => this.loadMe().subscribe()),
      // map vers void pour uniformiser le type de retour avec les autres methodes.
      map(() => void 0)
    );
  }

  setPattern(pattern: string): Observable<void> {
    return this.http.post<void>('/api/users/me/pattern', { pattern }).pipe(
      map(() => void 0)
    );
  }

  removePattern(): Observable<void> {
    return this.http.delete<void>('/api/users/me/pattern').pipe(
      map(() => void 0)
    );
  }

  register(username: string, email: string, password: string): Observable<void> {
    return this.http.post<AuthResponse>('/api/auth/register', {
      usernameUser: username,
      emailUser: email,
      passwordUser: password
    }).pipe(
      tap(res => localStorage.setItem(this.TOKEN_KEY, res.token)),
      tap(() => this.loadMe().subscribe()),
      map(() => void 0)
    );
  }

  logout(): void {
    localStorage.removeItem(this.TOKEN_KEY);
    this.currentUser.set(null);
  }

  getToken(): string | null {
    return localStorage.getItem(this.TOKEN_KEY);
  }

  loadMe(): Observable<UserProfile> {
    return this.http.get<UserProfile>('/api/users/me').pipe(
      tap(user => this.currentUser.set(user))
    );
  }
}
