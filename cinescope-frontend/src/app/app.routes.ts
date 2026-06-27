import { Routes } from '@angular/router';
import { MainLayoutComponent } from './layouts/main-layout/main-layout';
import { authGuard } from './core/guards/auth.guard';
import { adminGuard } from './core/guards/admin.guard';

export const routes: Routes = [
  {
    path: '',
    component: MainLayoutComponent,
    children: [
      {
        path: '',
        loadComponent: () => import('./features/home/home').then(m => m.HomeComponent)
      },
      {
        path: 'movies',
        loadComponent: () => import('./features/movies/movies-catalog').then(m => m.MoviesCatalogComponent)
      },
      {
        path: 'movies/:id',
        loadComponent: () => import('./features/movies/movie-detail/movie-detail').then(m => m.MovieDetailComponent)
      },
      {
        path: 'profile',
        loadComponent: () => import('./features/profile/profile').then(m => m.ProfileComponent),
        canActivate: [authGuard]
      },
      {
        path: 'profile/edit',
        loadComponent: () => import('./features/profile/edit-profile/edit-profile').then(m => m.EditProfileComponent),
        canActivate: [authGuard]
      },
      {
        path: 'profile/:id',
        loadComponent: () => import('./features/profile/profile').then(m => m.ProfileComponent)
      },
      {
        path: 'settings',
        loadComponent: () => import('./features/settings/settings').then(m => m.SettingsComponent),
        canActivate: [authGuard]
      },
      {
        path: 'admin',
        loadComponent: () => import('./features/admin/admin').then(m => m.AdminComponent),
        canActivate: [adminGuard]
      },
      {
        path: '**',
        loadComponent: () => import('./features/not-found/not-found').then(m => m.NotFoundComponent)
      }
    ]
  }
];
