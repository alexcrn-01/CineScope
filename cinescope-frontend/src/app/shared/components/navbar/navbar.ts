import { Component, signal, inject } from '@angular/core';
import { RouterLink, RouterLinkActive, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormControl, FormGroup, Validators } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { AuthService } from '../../../core/services/auth.service';
import { RegisterModalComponent } from '../register-modal/register-modal';
import { PatternLockComponent } from '../pattern-lock/pattern-lock';

@Component({
  selector: 'app-navbar',
  imports: [CommonModule, RouterLink, RouterLinkActive, ReactiveFormsModule, MatIconModule,
            RegisterModalComponent, PatternLockComponent],
  templateUrl: './navbar.html',
  styleUrl: './navbar.scss'
})
export class NavbarComponent {
  auth = inject(AuthService);
  private router = inject(Router);

  showLoginForm     = signal(false);
  showMfaForm       = signal(false);
  showRegisterModal = signal(false);
  loginError        = signal('');
  mfaEmail          = signal('');
  patternError      = signal(false);

  loginForm = new FormGroup({
    email:    new FormControl('', [Validators.required, Validators.email]),
    password: new FormControl('', Validators.required)
  });

  get isLoggedIn() { return this.auth.isLoggedIn(); }
  get currentUser() { return this.auth.currentUser(); }

  openLogin(): void {
    this.showLoginForm.set(true);
    this.loginError.set('');
  }

  closeLogin(): void {
    this.showLoginForm.set(false);
    this.showMfaForm.set(false);
    this.loginForm.reset();
    this.loginError.set('');
    this.patternError.set(false);
    this.mfaEmail.set('');
  }

  openRegister(): void {
    this.closeLogin();
    this.showRegisterModal.set(true);
  }

  submitLogin(): void {
    if (this.loginForm.invalid) return;
    const { email, password } = this.loginForm.value;
    this.auth.login(email!, password!).subscribe({
      next: (res) => {
        if (res.mfaPending) {
          this.mfaEmail.set(email!);
          this.showLoginForm.set(false);
          this.showMfaForm.set(true);
          this.loginError.set('');
        } else {
          this.showLoginForm.set(false);
        }
      },
      error: (err) => {
        if (err.status === 401 || err.status === 403) {
          this.loginError.set('Email ou mot de passe incorrect.');
        } else {
          this.loginError.set('Erreur serveur. Réessayez dans un moment.');
        }
      }
    });
  }

  submitPattern(pattern: string): void {
    this.auth.verifyPattern(this.mfaEmail(), pattern).subscribe({
      next: () => {
        this.showMfaForm.set(false);
        this.loginError.set('');
      },
      error: () => {
        this.patternError.set(true);
        setTimeout(() => this.patternError.set(false), 1200);
        this.loginError.set('Schéma incorrect, réessayez.');
      }
    });
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
