import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UserListSummary, UserListDetail } from '../models/user-list.model';

@Injectable({ providedIn: 'root' })
export class UserListService {
  constructor(private http: HttpClient) {}

  getLists(): Observable<UserListSummary[]> {
    return this.http.get<UserListSummary[]>('/api/lists');
  }

  createList(name: string): Observable<UserListSummary> {
    return this.http.post<UserListSummary>('/api/lists', { nameList: name });
  }

  getList(id: number): Observable<UserListDetail> {
    return this.http.get<UserListDetail>(`/api/lists/${id}`);
  }

  renameList(id: number, name: string): Observable<UserListSummary> {
    return this.http.put<UserListSummary>(`/api/lists/${id}`, { nameList: name });
  }

  deleteList(id: number): Observable<void> {
    return this.http.delete<void>(`/api/lists/${id}`);
  }

  addMovie(listId: number, movieId: number): Observable<UserListDetail> {
    return this.http.post<UserListDetail>(`/api/lists/${listId}/movies`, { idMovie: movieId });
  }

  removeMovie(listId: number, movieId: number): Observable<void> {
    return this.http.delete<void>(`/api/lists/${listId}/movies/${movieId}`);
  }
}
