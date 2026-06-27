import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { UserProfile, PublicUserProfile, UserStats } from '../models/user.model';
import { UserListSummary } from '../models/user-list.model';

@Injectable({ providedIn: 'root' })
export class UserService {
  constructor(private http: HttpClient) {}

  getProfile(id: number): Observable<PublicUserProfile> {
    return this.http.get<PublicUserProfile>(`/api/users/${id}`);
  }

  getStats(id: number): Observable<UserStats> {
    return this.http.get<UserStats>(`/api/users/${id}/stats`);
  }

  getUserLists(id: number): Observable<UserListSummary[]> {
    return this.http.get<UserListSummary[]>(`/api/users/${id}/lists`);
  }

  updateProfile(username: string, email: string): Observable<UserProfile> {
    return this.http.put<UserProfile>('/api/users/me', { usernameUser: username, emailUser: email });
  }

  changePassword(current: string, newPwd: string): Observable<void> {
    return this.http.put<void>('/api/users/me/password', {
      currentPasswordUser: current,
      newPasswordUser: newPwd
    });
  }

  followUser(id: number): Observable<void> {
    return this.http.post<void>(`/api/users/${id}/follow`, {});
  }

  unfollowUser(id: number): Observable<void> {
    return this.http.delete<void>(`/api/users/${id}/follow`);
  }
}
