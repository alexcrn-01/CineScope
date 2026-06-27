import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ReviewResponse } from '../models/review.model';
import { PageResponse } from '../models/page-response.model';

@Injectable({ providedIn: 'root' })
export class ReviewService {
  constructor(private http: HttpClient) {}

  getMovieReviews(movieId: number, page = 0): Observable<PageResponse<ReviewResponse>> {
    const params = new HttpParams().set('page', page);
    return this.http.get<PageResponse<ReviewResponse>>(`/api/movies/${movieId}/reviews`, { params });
  }

  createReview(movieId: number, rating: number, content: string): Observable<ReviewResponse> {
    return this.http.post<ReviewResponse>(`/api/movies/${movieId}/reviews`, {
      ratingReview: rating,
      contentReview: content
    });
  }

  updateReview(reviewId: number, rating: number, content: string): Observable<ReviewResponse> {
    return this.http.put<ReviewResponse>(`/api/reviews/${reviewId}`, {
      ratingReview: rating,
      contentReview: content
    });
  }

  deleteReview(reviewId: number): Observable<void> {
    return this.http.delete<void>(`/api/reviews/${reviewId}`);
  }

  likeReview(reviewId: number): Observable<void> {
    return this.http.post<void>(`/api/reviews/${reviewId}/like`, {});
  }

  unlikeReview(reviewId: number): Observable<void> {
    return this.http.delete<void>(`/api/reviews/${reviewId}/like`);
  }

  reportReview(reviewId: number, reason?: string): Observable<void> {
    return this.http.post<void>(`/api/reviews/${reviewId}/report`, { reasonReviewReport: reason ?? null });
  }
}
