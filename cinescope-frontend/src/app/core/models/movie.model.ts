export interface MovieSummary {
  idMovie: number;
  titleMovie: string;
  posterPathMovie: string | null;
  releaseDateMovie: string | null;
  averageRatingMovie: number | null;
  voteCountMovie: number | null;
}

export interface Genre {
  idGenre: number;
  nameGenre: string;
}

export interface Person {
  idPerson: number;
  namePerson: string;
  profilePathPerson: string | null;
}

export interface MovieDetail extends MovieSummary {
  originalTitleMovie: string | null;
  overviewMovie: string | null;
  runtimeMovie: number | null;
  genres: Genre[];
  directors: Person[];
  cast: Person[];
}
