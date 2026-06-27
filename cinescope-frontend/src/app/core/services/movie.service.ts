import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MovieSummary, MovieDetail } from '../models/movie.model';
import { PageResponse } from '../models/page-response.model';

@Injectable({ providedIn: 'root' })
export class MovieService {
  constructor(private http: HttpClient) {}

  // Construit les query params uniquement pour les filtres fournis.
  getMovies(params: {
    page?: number;
    size?: number;
    search?: string;
    genreId?: number;
    year?: number;
    sort?: string;
  } = {}): Observable<PageResponse<MovieSummary>> {
    let p = new HttpParams();
    if (params.page !== undefined) p = p.set('page', params.page);
    if (params.size !== undefined) p = p.set('size', params.size);
    if (params.search) p = p.set('search', params.search);
    if (params.genreId) p = p.set('genreId', params.genreId);
    if (params.year) p = p.set('year', params.year);
    if (params.sort) p = p.set('sort', params.sort);
    return this.http.get<PageResponse<MovieSummary>>('/api/movies', { params: p });
  }

  getMovie(id: number): Observable<MovieDetail> {
    return this.http.get<MovieDetail>(`/api/movies/${id}`);
  }

  // Raccourcis utilises par la page d'accueil pour les deux carrousels.
  getNewest(): Observable<PageResponse<MovieSummary>> {
    return this.getMovies({ size: 12, sort: 'releaseDateMovie,desc' });
  }

  getPopular(): Observable<PageResponse<MovieSummary>> {
    return this.getMovies({ size: 12, sort: 'voteCountMovie,desc' });
  }
}
