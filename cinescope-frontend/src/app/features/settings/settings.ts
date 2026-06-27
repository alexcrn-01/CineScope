import { Component, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { PatternLockComponent } from '../../shared/components/pattern-lock/pattern-lock';

type PatternStep = 'idle' | 'draw1' | 'draw2' | 'success' | 'mismatch' | 'removing';

@Component({
  selector: 'app-settings',
  imports: [CommonModule, RouterLink, PatternLockComponent],
  templateUrl: './settings.html',
  styleUrl: './settings.scss'
})
export class SettingsComponent {
  auth = inject(AuthService);

  // Machine d'etat simple pour guider l'utilisateur etape par etape lors de la configuration du schema.
  patternStep   = signal<PatternStep>('idle');
  patternFirst  = signal('');
  patternError  = signal(false);

  // TODO : le profil utilisateur ne retourne pas encore hasPattern — a connecter quand l'API l'expose.
  get hasPattern(): boolean {
    return false;
  }

  startSetPattern() {
    this.patternStep.set('draw1');
    this.patternFirst.set('');
    this.patternError.set(false);
  }

  cancelPattern() {
    this.patternStep.set('idle');
    this.patternFirst.set('');
    this.patternError.set(false);
  }

  onDraw1(pattern: string) {
    this.patternFirst.set(pattern);
    this.patternStep.set('draw2');
  }

  onDraw2(pattern: string) {
    if (pattern !== this.patternFirst()) {
      // Affiche l'erreur 1,2 seconde puis repart a la premiere etape.
      this.patternError.set(true);
      setTimeout(() => {
        this.patternError.set(false);
        this.patternStep.set('draw1');
        this.patternFirst.set('');
      }, 1200);
      return;
    }

    this.auth.setPattern(pattern).subscribe({
      next: () => {
        this.patternStep.set('success');
        // Retour a l'etat initial apres confirmation visuelle.
        setTimeout(() => this.patternStep.set('idle'), 2000);
      },
      error: () => this.patternStep.set('idle')
    });
  }

  removePattern() {
    this.patternStep.set('removing');
    this.auth.removePattern().subscribe({
      next: () => this.patternStep.set('idle'),
      error: () => this.patternStep.set('idle')
    });
  }
}
