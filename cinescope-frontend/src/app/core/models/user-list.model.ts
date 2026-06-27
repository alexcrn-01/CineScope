import { MovieSummary } from './movie.model';

export interface UserListSummary {
  idList: number;
  nameList: string;
  movieCount: number;
  createdAtList: string;
}

export interface UserListDetail {
  idList: number;
  nameList: string;
  createdAtList: string;
  movies: MovieSummary[];
}
