import { Component, signal, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormControl } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { debounceTime, distinctUntilChanged } from 'rxjs';
import { MovieCardComponent } from '../../shared/components/movie-card/movie-card';
import { PaginationComponent } from '../../shared/components/pagination/pagination';
import { MovieSummary } from '../../core/models/movie.model';
import { MovieService } from '../../core/services/movie.service';

interface Genre { idGenre: number; nameGenre: string; }

const SORT_OPTIONS = [
  { value: 'titleMovie,asc',          label: 'Titre A→Z' },
  { value: 'releaseDateMovie,desc',   label: 'Plus récents' },
  { value: 'averageRatingMovie,desc', label: 'Mieux notés' },
  { value: 'voteCountMovie,desc',     label: 'Plus populaires' },
];

@Component({
  selector: 'app-movies-catalog',
  imports: [CommonModule, ReactiveFormsModule, MovieCardComponent, PaginationComponent],
  templateUrl: './movies-catalog.html',
  styleUrl: './movies-catalog.scss'
})
export class MoviesCatalogComponent implements OnInit {
  private movieService = inject(MovieService);
  private http = inject(HttpClient);

  movies          = signal<MovieSummary[]>([]);
  page            = signal(1);
  totalPages      = signal(1);
  loading         = signal(false);
  loadError       = signal(false);
  showFilters     = signal(false);
  genres          = signal<Genre[]>([]);
  selectedGenreId = signal<number | null>(null);

  searchControl = new FormControl('');
  yearControl   = new FormControl('');
  sortControl   = new FormControl('titleMovie,asc');

  readonly sortOptions  = SORT_OPTIONS;
  readonly placeholders = Array.from({ length: 36 }, (_, i) => i);

  ngOnInit(): void {
    this.http.get<Genre[]>('/api/genres').subscribe({
      next: genres => this.genres.set(genres)
    });

    this.loadMovies();

    this.searchControl.valueChanges.pipe(
      debounceTime(400),
      distinctUntilChanged()
    ).subscribe(() => {
      this.page.set(1);
      this.loadMovies();
    });
  }

  loadMovies(): void {
    this.loading.set(true);
    this.loadError.set(false);
    const search  = this.searchControl.value || undefined;
    const year    = this.yearControl.value ? parseInt(this.yearControl.value, 10) : undefined;
    const genreId = this.selectedGenreId() ?? undefined;
    const sort    = this.sortControl.value ?? undefined;

    this.movieService.getMovies({ page: this.page() - 1, size: 36, search, year, genreId, sort }).subscribe({
      next: (r) => {
        this.movies.set(r.content);
        this.totalPages.set(r.totalPages || 1);
        this.loading.set(false);
      },
      error: () => {
        this.loading.set(false);
        this.loadError.set(true);
      }
    });
  }

  selectGenre(id: number | null): void {
    this.selectedGenreId.set(id);
    this.page.set(1);
    this.loadMovies();
  }

  onPageChange(p: number): void {
    this.page.set(p);
    this.loadMovies();
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  toggleFilters(): void {
    this.showFilters.update(v => !v);
  }

  applyFilters(): void {
    this.page.set(1);
    this.loadMovies();
  }

  resetFilters(): void {
    this.searchControl.setValue('');
    this.yearControl.setValue('');
    this.sortControl.setValue('titleMovie,asc');
    this.selectedGenreId.set(null);
    this.page.set(1);
    this.loadMovies();
  }
}
