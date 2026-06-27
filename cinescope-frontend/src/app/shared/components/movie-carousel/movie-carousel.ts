import { Component, input, ElementRef, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MovieSummary } from '../../../core/models/movie.model';
import { MovieCardComponent } from '../movie-card/movie-card';

@Component({
  selector: 'app-movie-carousel',
  imports: [CommonModule, MatIconModule, MovieCardComponent],
  templateUrl: './movie-carousel.html',
  styleUrl: './movie-carousel.scss'
})
export class MovieCarouselComponent {
  title = input<string>('');
  movies = input<MovieSummary[]>([]);

  @ViewChild('track') private track!: ElementRef<HTMLElement>;
  private readonly scrollAmount = 700;

  scrollLeft(): void {
    this.track.nativeElement.scrollBy({ left: -this.scrollAmount, behavior: 'smooth' });
  }

  scrollRight(): void {
    this.track.nativeElement.scrollBy({ left: this.scrollAmount, behavior: 'smooth' });
  }
}
