import { Component, output, signal, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormGroup, FormControl, Validators } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-register-modal',
  imports: [CommonModule, ReactiveFormsModule, MatIconModule],
  templateUrl: './register-modal.html',
  styleUrl: './register-modal.scss'
})
export class RegisterModalComponent {
  close = output<void>();

  auth = inject(AuthService);

  error = signal('');
  success = signal(false);

  form = new FormGroup({
    username: new FormControl('', [Validators.required, Validators.minLength(3)]),
    email: new FormControl('', [Validators.required, Validators.email]),
    password: new FormControl('', [Validators.required, Validators.minLength(6)]),
    acceptTerms: new FormControl(false, Validators.requiredTrue),
    ageConfirm: new FormControl(false, Validators.requiredTrue)
  });

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    const { username, email, password } = this.form.value;
    this.auth.register(username!, email!, password!).subscribe({
      next: () => {
        this.success.set(true);
        setTimeout(() => this.close.emit(), 1200);
      },
      error: (err) => {
        this.error.set(err.error?.message || err.error || 'Erreur lors de l\'inscription.');
      }
    });
  }

  onOverlayClick(event: MouseEvent): void {
    if ((event.target as HTMLElement).classList.contains('modal-overlay')) {
      this.close.emit();
    }
  }
}
