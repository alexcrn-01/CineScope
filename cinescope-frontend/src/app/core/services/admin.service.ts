import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AdminUser } from '../models/user.model';
import { ReviewReportResponse } from '../models/review.model';
import { PageResponse } from '../models/page-response.model';

@Injectable({ providedIn: 'root' })
export class AdminService {
  constructor(private http: HttpClient) {}

  getUsers(page = 0, size = 20): Observable<PageResponse<AdminUser>> {
    const params = new HttpParams().set('page', page).set('size', size);
    return this.http.get<PageResponse<AdminUser>>('/api/admin/users', { params });
  }

  updateRole(userId: number, role: 'USER' | 'ADMIN'): Observable<AdminUser> {
    return this.http.put<AdminUser>(`/api/admin/users/${userId}/role`, { roleUser: role });
  }

  blockUser(userId: number): Observable<void> {
    return this.http.post<void>(`/api/admin/users/${userId}/block`, {});
  }

  unblockUser(userId: number): Observable<void> {
    return this.http.delete<void>(`/api/admin/users/${userId}/block`);
  }

  getReports(page = 0, size = 20): Observable<PageResponse<ReviewReportResponse>> {
    const params = new HttpParams().set('page', page).set('size', size);
    return this.http.get<PageResponse<ReviewReportResponse>>('/api/admin/reports', { params });
  }

  dismissReport(reviewId: number, userId: number): Observable<void> {
    return this.http.delete<void>(`/api/admin/reports/${reviewId}/${userId}`);
  }

  importMovies(list: string, pages: number): Observable<{ genresSynced: number; moviesCreated: number; moviesUpdated: number }> {
    const params = new HttpParams().set('list', list).set('pages', pages);
    return this.http.post<{ genresSynced: number; moviesCreated: number; moviesUpdated: number }>(
      '/api/admin/movies/import', {}, { params }
    );
  }
}
