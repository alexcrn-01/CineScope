import { Component, signal, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators, FormControl } from '@angular/forms';
import { Router } from '@angular/router';
import { debounceTime, distinctUntilChanged, switchMap } from 'rxjs/operators';
import { of } from 'rxjs';
import { AuthService } from '../../../core/services/auth.service';
import { UserService } from '../../../core/services/user.service';
import { LibraryService } from '../../../core/services/library.service';
import { MovieService } from '../../../core/services/movie.service';
import { FavoriteEntry } from '../../../core/models/user.model';
import { MovieSummary } from '../../../core/models/movie.model';

const TMDB_IMG = 'https://image.tmdb.org/t/p/w200';

@Component({
  selector: 'app-edit-profile',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './edit-profile.html',
  styleUrl: './edit-profile.scss'
})
export class EditProfileComponent implements OnInit {
  private fb        = inject(FormBuilder);
  private router    = inject(Router);
  private auth      = inject(AuthService);
  private userSvc   = inject(UserService);
  private libSvc    = inject(LibraryService);
  private movieSvc  = inject(MovieService);

  profileForm: FormGroup;
  passwordForm: FormGroup;

  favoriteMovies = signal<(FavoriteEntry | null)[]>([null, null, null, null]);
  saveMsg    = signal('');
  savePwdMsg = signal('');

  // Movie picker
  pickerSlot    = signal<number | null>(null);
  searchCtrl    = new FormControl('');
  searchResults = signal<MovieSummary[]>([]);
  searching     = signal(false);

  readonly tmdbImg = TMDB_IMG;

  constructor() {
    this.profileForm = this.fb.group({
      username: ['', [Validators.required, Validators.minLength(3)]],
      email:    ['', [Validators.required, Validators.email]]
    });

    this.passwordForm = this.fb.group({
      current:  ['', Validators.required],
      newPwd:   ['', [Validators.required, Validators.minLength(6)]],
      confirm:  ['']
    });

    this.searchCtrl.valueChanges.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      switchMap(q => {
        if (!q || q.trim().length < 2) { this.searchResults.set([]); return of(null); }
        this.searching.set(true);
        return this.movieSvc.getMovies({ search: q, page: 0, size: 8 });
      })
    ).subscribe(res => {
      this.searching.set(false);
      if (res) this.searchResults.set(res.content);
    });
  }

  ngOnInit(): void {
    const user = this.auth.currentUser();
    if (user) {
      this.profileForm.patchValue({ username: user.usernameUser, email: user.emailUser });
      this.favoriteMovies.set([
        ...(user.favoriteMovies?.slice(0, 4) ?? []),
        ...Array(Math.max(0, 4 - (user.favoriteMovies?.length ?? 0))).fill(null)
      ]);
    }
  }

  openPicker(index: number): void {
    this.pickerSlot.set(index);
    this.searchCtrl.setValue('');
    this.searchResults.set([]);
  }

  closePicker(): void {
    this.pickerSlot.set(null);
    this.searchCtrl.setValue('');
    this.searchResults.set([]);
  }

  pickMovie(movie: MovieSummary): void {
    const slot = this.pickerSlot();
    if (slot === null) return;
    this.libSvc.addFavorite(movie.idMovie, slot + 1).subscribe(() => {
      const favEntry: FavoriteEntry = {
        idMovie: movie.idMovie,
        titleMovie: movie.titleMovie,
        posterPathMovie: movie.posterPathMovie,
        releaseDateMovie: movie.releaseDateMovie,
        averageRatingMovie: movie.averageRatingMovie,
        positionUserFavorite: slot + 1
      };
      this.favoriteMovies.update(favs => {
        const updated = [...favs];
        updated[slot] = favEntry;
        return updated;
      });
      this.closePicker();
    });
  }

  saveProfile(): void {
    if (this.profileForm.invalid) return;
    const { username, email } = this.profileForm.value;
    this.userSvc.updateProfile(username, email).subscribe({
      next: (u) => {
        this.auth.currentUser.update(cur => cur ? { ...cur, usernameUser: u.usernameUser, emailUser: u.emailUser } : cur);
        this.saveMsg.set('Profil mis à jour !');
        setTimeout(() => this.saveMsg.set(''), 3000);
      },
      error: (err) => this.saveMsg.set(err.error || 'Erreur lors de la mise à jour.')
    });
  }

  changePassword(): void {
    const { current, newPwd, confirm } = this.passwordForm.value;
    if (newPwd !== confirm) { this.savePwdMsg.set('Les mots de passe ne correspondent pas.'); return; }
    this.userSvc.changePassword(current, newPwd).subscribe({
      next: () => {
        this.savePwdMsg.set('Mot de passe modifié !');
        this.passwordForm.reset();
        setTimeout(() => this.savePwdMsg.set(''), 3000);
      },
      error: (err) => this.savePwdMsg.set(err.error || 'Mot de passe actuel incorrect.')
    });
  }

  removeFavorite(index: number): void {
    const movies = [...this.favoriteMovies()];
    const movie = movies[index];
    if (movie) {
      this.libSvc.removeFavorite(movie.idMovie).subscribe(() => {
        movies[index] = null;
        this.favoriteMovies.set(movies);
      });
    }
  }

  posterUrl(path: string | null): string | null {
    return path ? TMDB_IMG + path : null;
  }
}
