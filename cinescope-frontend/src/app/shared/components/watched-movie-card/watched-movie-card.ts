import { Component, input, output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MovieCardComponent } from '../movie-card/movie-card';
import { MovieSummary } from '../../../core/models/movie.model';
import { WatchedEntry } from '../../../core/models/user.model';

@Component({
  selector: 'app-watched-movie-card',
  imports: [CommonModule, MovieCardComponent],
  templateUrl: './watched-movie-card.html',
  styleUrl: './watched-movie-card.scss'
})
export class WatchedMovieCardComponent {
  entry  = input<WatchedEntry | null>(null);
  userRating = input<number>(0);

  rateMovie = output<number>();

  readonly stars = [1, 2, 3, 4, 5];

  get asMovieSummary(): MovieSummary | null {
    const e = this.entry();
    if (!e) return null;
    return {
      idMovie: e.idMovie,
      titleMovie: e.titleMovie,
      posterPathMovie: e.posterPathMovie,
      releaseDateMovie: e.releaseDateMovie,
      averageRatingMovie: e.averageRatingMovie,
      voteCountMovie: null
    };
  }

  rate(value: number): void {
    this.rateMovie.emit(value);
  }
}
