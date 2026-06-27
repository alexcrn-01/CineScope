import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ActivityResponse } from '../models/activity.model';
import { PageResponse } from '../models/page-response.model';

@Injectable({ providedIn: 'root' })
export class FeedService {
  constructor(private http: HttpClient) {}

  getFeed(page = 0, size = 20): Observable<PageResponse<ActivityResponse>> {
    const params = new HttpParams().set('page', page).set('size', size);
    return this.http.get<PageResponse<ActivityResponse>>('/api/feed', { params });
  }
}
