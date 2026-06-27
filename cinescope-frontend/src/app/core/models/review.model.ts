export interface ReviewResponse {
  idReview: number;
  idMovie: number;
  idUser: number;
  usernameUser: string;
  ratingReview: number;
  contentReview: string | null;
  createdAtReview: string;
  updatedAtReview: string | null;
  likeCount: number;
}

export interface ReviewReportResponse {
  idReporter: number;
  usernameReporter: string;
  reasonReviewReport: string | null;
  createdAtReviewReport: string;
  idReview: number;
  ratingReview: number;
  contentReview: string | null;
  idReviewAuthor: number;
  usernameReviewAuthor: string;
  idMovie: number;
  titleMovie: string;
}
