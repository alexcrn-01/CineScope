import { MovieSummary } from './movie.model';

export interface ActivityResponse {
  idActivity: number;
  idUser: number;
  usernameUser: string;
  typeActivity: string;
  movie: MovieSummary;
  createdAtActivity: string;
}
