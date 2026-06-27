import { Component, signal, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { ReactiveFormsModule, FormControl } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { MovieDetail } from '../../../core/models/movie.model';
import { ReviewResponse } from '../../../core/models/review.model';
import { MovieService } from '../../../core/services/movie.service';
import { ReviewService } from '../../../core/services/review.service';
import { LibraryService } from '../../../core/services/library.service';
import { AuthService } from '../../../core/services/auth.service';

const TMDB_IMG = 'https://image.tmdb.org/t/p/w500';

@Component({
  selector: 'app-movie-detail',
  imports: [CommonModule, ReactiveFormsModule, MatIconModule],
  templateUrl: './movie-detail.html',
  styleUrl: './movie-detail.scss'
})
export class MovieDetailComponent implements OnInit {
  private route  = inject(ActivatedRoute);
  private movieSvc  = inject(MovieService);
  private reviewSvc = inject(ReviewService);
  private libSvc    = inject(LibraryService);
  auth = inject(AuthService);

  movie     = signal<MovieDetail | null>(null);
  reviews   = signal<ReviewResponse[]>([]);
  isWatched = signal(false);
  inWatchlist = signal(false);
  inFavorites = signal(false);
  userRating  = signal(0);
  userReviewId = signal<number | null>(null);
  reviewContent = new FormControl('');
  loading    = signal(true);
  actionMsg  = signal('');

  readonly stars = [1, 2, 3, 4, 5];
  readonly ratingBars = [10, 20, 35, 55, 80, 65, 45, 28, 15, 5];

  get posterUrl(): string | null {
    const p = this.movie()?.posterPathMovie;
    return p ? TMDB_IMG + p : null;
  }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.movieSvc.getMovie(id).subscribe({
      next: m => {
        this.movie.set(m);
        this.loading.set(false);
      },
      error: () => this.loading.set(false)
    });

    if (this.auth.isLoggedIn()) {
      this.libSvc.getFavorites().subscribe(favs => {
        this.inFavorites.set(favs.some(f => f.idMovie === id));
      });
    }

    this.reviewSvc.getMovieReviews(id).subscribe(r => {
      this.reviews.set(r.content);
      if (this.auth.isLoggedIn()) {
        const mine = r.content.find(rv => rv.idUser === this.auth.currentUser()?.idUser);
        if (mine) {
          this.userRating.set(mine.ratingReview);
          this.reviewContent.setValue(mine.contentReview || '');
          this.userReviewId.set(mine.idReview);
        }
      }
    });
  }

  toggleWatched(): void {
    if (!this.auth.isLoggedIn()) { this.actionMsg.set('Connectez-vous pour marquer un film.'); return; }
    const id = this.movie()!.idMovie;
    if (this.isWatched()) {
      this.libSvc.removeWatched(id).subscribe(() => this.isWatched.set(false));
    } else {
      this.libSvc.markAsWatched(id).subscribe(() => this.isWatched.set(true));
    }
  }

  toggleWatchlist(): void {
    if (!this.auth.isLoggedIn()) { this.actionMsg.set('Connectez-vous pour ajouter à la watchlist.'); return; }
    const id = this.movie()!.idMovie;
    if (this.inWatchlist()) {
      this.libSvc.removeFromWatchlist(id).subscribe(() => this.inWatchlist.set(false));
    } else {
      this.libSvc.addToWatchlist(id).subscribe(() => this.inWatchlist.set(true));
    }
  }

  toggleFavorite(): void {
    if (!this.auth.isLoggedIn()) { this.actionMsg.set('Connectez-vous pour ajouter aux favoris.'); return; }
    const id = this.movie()!.idMovie;
    if (this.inFavorites()) {
      this.libSvc.removeFavorite(id).subscribe(() => this.inFavorites.set(false));
    } else {
      this.libSvc.addFavorite(id).subscribe(() => this.inFavorites.set(true));
    }
  }

  setRating(v: number): void {
    if (!this.auth.isLoggedIn()) { this.actionMsg.set('Connectez-vous pour noter un film.'); return; }
    this.userRating.set(v === this.userRating() ? 0 : v);
  }

  submitReview(): void {
    if (!this.auth.isLoggedIn()) { this.actionMsg.set('Connectez-vous pour écrire une review.'); return; }
    const id = this.movie()!.idMovie;
    const rating = this.userRating();
    const content = this.reviewContent.value || '';
    if (!rating) { this.actionMsg.set('Donnez une note avant de soumettre.'); return; }

    if (this.userReviewId()) {
      this.reviewSvc.updateReview(this.userReviewId()!, rating, content).subscribe(r => {
        this.actionMsg.set('Review mise à jour !');
        this.updateReviewsList(r);
      });
    } else {
      this.reviewSvc.createReview(id, rating, content).subscribe(r => {
        this.actionMsg.set('Review publiée !');
        this.userReviewId.set(r.idReview);
        this.reviews.update(rs => [r, ...rs]);
      });
    }
  }

  private updateReviewsList(updated: ReviewResponse): void {
    this.reviews.update(rs => rs.map(r => r.idReview === updated.idReview ? updated : r));
  }

  formatRuntime(minutes: number | null): string {
    if (!minutes) return '';
    const h = Math.floor(minutes / 60);
    const m = minutes % 60;
    return h > 0 ? `${h}h ${m}min` : `${m}min`;
  }
}
