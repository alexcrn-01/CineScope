import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MovieSummary } from '../models/movie.model';
import { WatchedEntry, FavoriteEntry as FavEntry } from '../models/user.model';
import { PageResponse } from '../models/page-response.model';

@Injectable({ providedIn: 'root' })
export class LibraryService {
  constructor(private http: HttpClient) {}

  getWatchlist(page = 0, size = 20): Observable<PageResponse<MovieSummary>> {
    const params = new HttpParams().set('page', page).set('size', size);
    return this.http.get<PageResponse<MovieSummary>>('/api/watchlist', { params });
  }

  addToWatchlist(idMovie: number): Observable<MovieSummary> {
    return this.http.post<MovieSummary>('/api/watchlist', { idMovie });
  }

  removeFromWatchlist(movieId: number): Observable<void> {
    return this.http.delete<void>(`/api/watchlist/${movieId}`);
  }

  getWatched(page = 0, size = 20): Observable<PageResponse<WatchedEntry>> {
    const params = new HttpParams().set('page', page).set('size', size);
    return this.http.get<PageResponse<WatchedEntry>>('/api/watched', { params });
  }

  markAsWatched(idMovie: number, watchedDate?: string): Observable<WatchedEntry> {
    return this.http.post<WatchedEntry>('/api/watched', {
      idMovie,
      watchedDateUserMovieWatched: watchedDate ?? null
    });
  }

  removeWatched(movieId: number): Observable<void> {
    return this.http.delete<void>(`/api/watched/${movieId}`);
  }

  getFavorites(): Observable<FavEntry[]> {
    return this.http.get<FavEntry[]>('/api/favorites');
  }

  addFavorite(idMovie: number, position?: number): Observable<FavEntry> {
    return this.http.post<FavEntry>('/api/favorites', { idMovie, positionUserFavorite: position ?? null });
  }

  removeFavorite(movieId: number): Observable<void> {
    return this.http.delete<void>(`/api/favorites/${movieId}`);
  }
}
