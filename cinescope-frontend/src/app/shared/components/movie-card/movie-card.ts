import { Component, input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MovieSummary } from '../../../core/models/movie.model';

const TMDB_IMG = 'https://image.tmdb.org/t/p/w500';

@Component({
  selector: 'app-movie-card',
  imports: [CommonModule, RouterLink],
  templateUrl: './movie-card.html',
  styleUrl: './movie-card.scss'
})
export class MovieCardComponent {
  movie = input<MovieSummary | null>(null);

  get posterUrl(): string | null {
    const path = this.movie()?.posterPathMovie;
    return path ? TMDB_IMG + path : null;
  }
}
