import { Component, signal, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdminService } from '../../core/services/admin.service';
import { PaginationComponent } from '../../shared/components/pagination/pagination';
import { AdminUser } from '../../core/models/user.model';
import { ReviewReportResponse } from '../../core/models/review.model';
import { forkJoin } from 'rxjs';

type AdminTab = 'users' | 'reports' | 'import';

interface ImportResult {
  list: string;
  genresSynced: number;
  moviesCreated: number;
  moviesUpdated: number;
}

@Component({
  selector: 'app-admin',
  imports: [CommonModule, PaginationComponent],
  templateUrl: './admin.html',
  styleUrl: './admin.scss'
})
export class AdminComponent implements OnInit {
  private adminSvc = inject(AdminService);

  activeTab = signal<AdminTab>('users');

  users      = signal<AdminUser[]>([]);
  usersPage  = signal(1);
  usersTotalPages = signal(1);

  reports       = signal<ReviewReportResponse[]>([]);
  reportsPage   = signal(1);
  reportsTotalPages = signal(1);

  actionMsg = signal('');

  // Import state
  importPages  = signal(10);
  importing    = signal(false);
  importLog    = signal<ImportResult[]>([]);
  importingList = signal('');

  readonly tmdbLists = [
    { key: 'popular',    label: 'Populaires' },
    { key: 'top_rated',  label: 'Mieux notés' },
    { key: 'now_playing', label: 'En ce moment' },
    { key: 'upcoming',   label: 'À venir' }
  ];

  ngOnInit(): void {
    this.loadUsers(1);
    this.loadReports(1);
  }

  loadUsers(page: number): void {
    this.adminSvc.getUsers(page - 1, 20).subscribe(r => {
      this.users.set(r.content);
      this.usersTotalPages.set(r.totalPages);
    });
  }

  loadReports(page: number): void {
    this.adminSvc.getReports(page - 1, 20).subscribe(r => {
      this.reports.set(r.content);
      this.reportsTotalPages.set(r.totalPages);
    });
  }

  blockUser(user: AdminUser): void {
    const obs = user.enabledUser
      ? this.adminSvc.blockUser(user.idUser)
      : this.adminSvc.unblockUser(user.idUser);
    obs.subscribe(() => {
      this.users.update(us => us.map(u =>
        u.idUser === user.idUser ? { ...u, enabledUser: !u.enabledUser } : u
      ));
      this.actionMsg.set(`Utilisateur ${user.enabledUser ? 'bloqué' : 'débloqué'}.`);
      setTimeout(() => this.actionMsg.set(''), 3000);
    });
  }

  updateRole(user: AdminUser, role: 'USER' | 'ADMIN'): void {
    this.adminSvc.updateRole(user.idUser, role).subscribe(updated => {
      this.users.update(us => us.map(u => u.idUser === updated.idUser ? updated : u));
    });
  }

  dismissReport(report: ReviewReportResponse): void {
    this.adminSvc.dismissReport(report.idReview, report.idReporter).subscribe(() => {
      this.reports.update(rs => rs.filter(r =>
        !(r.idReview === report.idReview && r.idReporter === report.idReporter)
      ));
    });
  }

  onUsersPageChange(p: number): void {
    this.usersPage.set(p);
    this.loadUsers(p);
  }

  onReportsPageChange(p: number): void {
    this.reportsPage.set(p);
    this.loadReports(p);
  }

  importList(listKey: string): void {
    if (this.importing()) return;
    this.importing.set(true);
    this.importingList.set(listKey);
    this.adminSvc.importMovies(listKey, this.importPages()).subscribe({
      next: res => {
        this.importLog.update(log => [...log, { list: listKey, ...res }]);
        this.importing.set(false);
        this.importingList.set('');
      },
      error: () => {
        this.importing.set(false);
        this.importingList.set('');
      }
    });
  }

  importAll(): void {
    if (this.importing()) return;
    this.importing.set(true);
    this.importLog.set([]);
    const pages = this.importPages();

    const doNext = (idx: number) => {
      if (idx >= this.tmdbLists.length) {
        this.importing.set(false);
        this.importingList.set('');
        return;
      }
      const list = this.tmdbLists[idx];
      this.importingList.set(list.key);
      this.adminSvc.importMovies(list.key, pages).subscribe({
        next: res => {
          this.importLog.update(log => [...log, { list: list.key, ...res }]);
          doNext(idx + 1);
        },
        error: () => doNext(idx + 1)
      });
    };

    doNext(0);
  }
}
