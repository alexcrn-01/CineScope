import { MovieSummary } from './movie.model';

export interface FavoriteEntry {
  idMovie: number;
  titleMovie: string;
  posterPathMovie: string | null;
  releaseDateMovie: string | null;
  averageRatingMovie: number | null;
  positionUserFavorite: number | null;
}

export interface UserProfile {
  idUser: number;
  usernameUser: string;
  emailUser: string;
  roleUser: string;
  createdAtUser: string;
  favoriteMovies: FavoriteEntry[];
}

export interface PublicUserProfile {
  idUser: number;
  usernameUser: string;
  createdAtUser: string;
  favoriteMovies: FavoriteEntry[];
}

export interface UserStats {
  idUser: number;
  watchedMoviesCount: number;
  totalWatchTimeMinutes: number;
  favoriteGenres: { nameGenre: string; count: number }[];
}

export interface AdminUser {
  idUser: number;
  usernameUser: string;
  emailUser: string;
  roleUser: string;
  enabledUser: boolean;
  createdAtUser: string;
}

export interface WatchedEntry {
  idMovie: number;
  titleMovie: string;
  posterPathMovie: string | null;
  releaseDateMovie: string | null;
  averageRatingMovie: number | null;
  watchedDateUserMovieWatched: string | null;
  ratingUserMovieWatched: number | null;
}
