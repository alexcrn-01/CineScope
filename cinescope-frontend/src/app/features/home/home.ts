import { Component, signal, OnInit, inject } from '@angular/core';
import { MovieCarouselComponent } from '../../shared/components/movie-carousel/movie-carousel';
import { MovieSummary } from '../../core/models/movie.model';
import { MovieService } from '../../core/services/movie.service';

@Component({
  selector: 'app-home',
  imports: [MovieCarouselComponent],
  templateUrl: './home.html',
  styleUrl: './home.scss'
})
export class HomeComponent implements OnInit {
  private movieService = inject(MovieService);

  newestMovies  = signal<MovieSummary[]>([]);
  popularMovies = signal<MovieSummary[]>([]);
  loadError     = signal(false);

  ngOnInit(): void {
    this.movieService.getNewest().subscribe({
      next: r => this.newestMovies.set(r.content),
      error: () => this.loadError.set(true)
    });
    this.movieService.getPopular().subscribe({
      next: r => this.popularMovies.set(r.content),
      error: () => this.loadError.set(true)
    });
  }
}
