import { Component, signal, OnInit, inject, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, ActivatedRoute } from '@angular/router';
import { ReactiveFormsModule, FormControl } from '@angular/forms';
import { MatIconModule } from '@angular/material/icon';
import { MovieCardComponent } from '../../shared/components/movie-card/movie-card';
import { WatchedMovieCardComponent } from '../../shared/components/watched-movie-card/watched-movie-card';
import { PaginationComponent } from '../../shared/components/pagination/pagination';
import { AuthService } from '../../core/services/auth.service';
import { UserService } from '../../core/services/user.service';
import { LibraryService } from '../../core/services/library.service';
import { ReviewService } from '../../core/services/review.service';
import { FeedService } from '../../core/services/feed.service';
import { UserListService } from '../../core/services/user-list.service';
import { PublicUserProfile, UserStats, WatchedEntry } from '../../core/models/user.model';
import { MovieSummary } from '../../core/models/movie.model';
import { ReviewResponse } from '../../core/models/review.model';
import { ActivityResponse } from '../../core/models/activity.model';
import { UserListSummary, UserListDetail } from '../../core/models/user-list.model';

type ProfileTab = 'profil' | 'activite' | 'films' | 'reviews' | 'watchlist' | 'listes' | 'social';

@Component({
  selector: 'app-profile',
  imports: [CommonModule, RouterLink, ReactiveFormsModule, MatIconModule,
            MovieCardComponent, WatchedMovieCardComponent, PaginationComponent],
  templateUrl: './profile.html',
  styleUrl: './profile.scss'
})
export class ProfileComponent implements OnInit {
  auth    = inject(AuthService);
  private route      = inject(ActivatedRoute);
  private userSvc    = inject(UserService);
  private libSvc     = inject(LibraryService);
  private reviewSvc  = inject(ReviewService);
  private feedSvc    = inject(FeedService);
  private listSvc    = inject(UserListService);

  profile     = signal<PublicUserProfile | null>(null);
  stats       = signal<UserStats | null>(null);
  activeTab   = signal<ProfileTab>('profil');
  isOwnProfile = signal(false);

  watchedMovies   = signal<WatchedEntry[]>([]);
  watchlistMovies = signal<MovieSummary[]>([]);
  reviews         = signal<ReviewResponse[]>([]);
  activities      = signal<ActivityResponse[]>([]);
  userLists       = signal<UserListSummary[]>([]);
  openList        = signal<UserListDetail | null>(null);
  newListName     = new FormControl('');
  createListMode  = signal(false);

  filmsPage      = signal(1); filmsTotalPages    = signal(1);
  watchlistPage  = signal(1); watchlistTotalPages = signal(1);
  reviewsPage    = signal(1); reviewsTotalPages   = signal(1);

  readonly tabs: { key: ProfileTab; label: string }[] = [
    { key: 'profil',    label: 'Profil' },
    { key: 'activite',  label: 'Activité' },
    { key: 'films',     label: 'Films' },
    { key: 'reviews',   label: 'Reviews' },
    { key: 'watchlist', label: 'Watchlist' },
    { key: 'listes',    label: 'Listes' },
    { key: 'social',    label: 'Social' },
  ];

  readonly starsArray = [1, 2, 3, 4, 5];
  readonly placeholders4  = [1, 2, 3, 4];
  readonly placeholders18 = Array.from({ length: 18 }, (_, i) => i);

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    const currentUserId = this.auth.currentUser()?.idUser;

    if (!idParam && currentUserId) {
      this.isOwnProfile.set(true);
      this.loadProfile(currentUserId);
    } else if (idParam) {
      const id = parseInt(idParam, 10);
      this.isOwnProfile.set(id === currentUserId);
      this.loadProfile(id);
    }
  }

  private loadProfile(id: number): void {
    this.userSvc.getProfile(id).subscribe(p => this.profile.set(p));
    this.userSvc.getStats(id).subscribe(s => this.stats.set(s));
    this.userSvc.getUserLists(id).subscribe(l => this.userLists.set(l));
  }

  setTab(tab: ProfileTab): void {
    this.activeTab.set(tab);
    const id = this.profile()?.idUser;
    if (!id) return;

    if (tab === 'films' && !this.watchedMovies().length && this.isOwnProfile()) {
      this.loadWatched(1);
    }
    if (tab === 'watchlist' && !this.watchlistMovies().length && this.isOwnProfile()) {
      this.loadWatchlist(1);
    }
    if (tab === 'reviews' && !this.reviews().length) {
      this.loadReviews(1);
    }
    if (tab === 'activite' && !this.activities().length && this.isOwnProfile()) {
      this.feedSvc.getFeed().subscribe(r => this.activities.set(r.content));
    }
  }

  loadWatched(page: number): void {
    this.libSvc.getWatched(page - 1, 18).subscribe(r => {
      this.watchedMovies.set(r.content);
      this.filmsTotalPages.set(r.totalPages);
    });
  }

  loadWatchlist(page: number): void {
    this.libSvc.getWatchlist(page - 1, 18).subscribe(r => {
      this.watchlistMovies.set(r.content);
      this.watchlistTotalPages.set(r.totalPages);
    });
  }

  loadReviews(page: number): void {
    // Reviews are per movie, not per user - show profile's fav context for now
    // We load from profile's recently watched if available
  }

  onFilmsPageChange(p: number): void {
    this.filmsPage.set(p);
    this.loadWatched(p);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  onWatchlistPageChange(p: number): void {
    this.watchlistPage.set(p);
    this.loadWatchlist(p);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  openListDetail(id: number): void {
    this.listSvc.getList(id).subscribe(l => this.openList.set(l));
  }

  closeList(): void {
    this.openList.set(null);
  }

  createList(): void {
    const name = this.newListName.value?.trim();
    if (!name) return;
    this.listSvc.createList(name).subscribe(l => {
      this.userLists.update(ls => [l, ...ls]);
      this.newListName.reset();
      this.createListMode.set(false);
    });
  }

  deleteList(id: number): void {
    this.listSvc.deleteList(id).subscribe(() => {
      this.userLists.update(ls => ls.filter(l => l.idList !== id));
      if (this.openList()?.idList === id) this.openList.set(null);
    });
  }

  activityLabel(type: string): string {
    const map: Record<string, string> = {
      'REVIEW_CREATED':   'a écrit une review pour',
      'WATCHLIST_ADDED':  'a ajouté à sa watchlist',
      'WATCHED_ADDED':    'a regardé',
      'FAVORITE_ADDED':   'a ajouté en favori',
      'LIST_MOVIE_ADDED': 'a ajouté à une liste'
    };
    return map[type] || type;
  }
}
