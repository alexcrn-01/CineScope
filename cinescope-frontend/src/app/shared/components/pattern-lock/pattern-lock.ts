import {
  Component, ElementRef, ViewChild, AfterViewInit, OnDestroy, OnChanges,
  SimpleChanges, Output, EventEmitter, Input, ChangeDetectionStrategy
} from '@angular/core';

// OnPush n'affecte pas le rendu : le canvas est dessine de facon imperative via requestAnimationFrame,
// pas par le mecanisme de detection de changements Angular.
@Component({
  selector: 'app-pattern-lock',
  standalone: true,
  changeDetection: ChangeDetectionStrategy.OnPush,
  template: `
    <canvas #canvas
      (mousedown)="onStart($event)"
      (mousemove)="onMove($event)"
      (mouseup)="onEnd()"
      (mouseleave)="onCancel()"
      (touchstart)="onTouchStart($event)"
      (touchmove)="onTouchMove($event)"
      (touchend)="onEnd()"
      style="display:block; cursor:crosshair; touch-action:none; border-radius:12px;">
    </canvas>
  `
})
export class PatternLockComponent implements AfterViewInit, OnChanges, OnDestroy {
  @ViewChild('canvas') canvasRef!: ElementRef<HTMLCanvasElement>;
  @Input() size = 240;
  // Quand showError passe de true a false, ngOnChanges remet le schema a zero.
  @Input() showError = false;
  // Emet la sequence de points sous forme "0,3,6,7" quand au moins 4 points sont relies.
  @Output() patternComplete = new EventEmitter<string>();

  private ctx!: CanvasRenderingContext2D;
  private dots: { x: number; y: number }[] = [];
  private selected: number[] = [];
  private drawing = false;
  private mouse = { x: 0, y: 0 };
  private animFrame: number | null = null;

  private readonly ACCENT = '#f0c040';
  private readonly ERROR_COLOR = '#e74c3c';
  private readonly DIM = '#3a3a3a';
  private readonly DOT_R = 10;
  // Zone de detection plus large que le point visible pour faciliter la saisie.
  private readonly HIT_R = 32;

  ngAfterViewInit() {
    const canvas = this.canvasRef.nativeElement;
    canvas.width = this.size;
    canvas.height = this.size;
    this.ctx = canvas.getContext('2d')!;
    this.buildDots();
    this.render();
  }

  ngOnChanges(changes: SimpleChanges) {
    if (changes['showError'] && this.ctx) {
      this.render();
      // Quand l'erreur disparait (false apres true), on efface le schema pour permettre un nouvel essai.
      if (!changes['showError'].currentValue && !changes['showError'].firstChange) {
        this.selected = [];
        this.render();
      }
    }
  }

  ngOnDestroy() {
    if (this.animFrame !== null) cancelAnimationFrame(this.animFrame);
  }

  // Calcule les positions des 9 points sur une grille 3x3 avec un padding uniforme.
  private buildDots() {
    const pad = 44;
    const step = (this.size - 2 * pad) / 2;
    this.dots = [];
    for (let r = 0; r < 3; r++) {
      for (let c = 0; c < 3; c++) {
        this.dots.push({ x: pad + c * step, y: pad + r * step });
      }
    }
  }

  private render() {
    if (!this.ctx) return;
    const ctx = this.ctx;
    const accentColor = this.showError ? this.ERROR_COLOR : this.ACCENT;
    const lineColor = this.showError ? 'rgba(231,76,60,0.45)' : 'rgba(240,192,64,0.45)';
    const glowColor = this.showError ? 'rgba(231,76,60,0.12)' : 'rgba(240,192,64,0.12)';

    ctx.clearRect(0, 0, this.size, this.size);

    // Connection lines
    if (this.selected.length >= 1) {
      ctx.save();
      ctx.beginPath();
      ctx.strokeStyle = lineColor;
      ctx.lineWidth = 2.5;
      ctx.lineCap = 'round';
      ctx.lineJoin = 'round';
      ctx.moveTo(this.dots[this.selected[0]].x, this.dots[this.selected[0]].y);
      for (let i = 1; i < this.selected.length; i++) {
        ctx.lineTo(this.dots[this.selected[i]].x, this.dots[this.selected[i]].y);
      }
      // Segment dynamique vers la position actuelle de la souris pendant le dessin.
      if (this.drawing) ctx.lineTo(this.mouse.x, this.mouse.y);
      ctx.stroke();
      ctx.restore();
    }

    // Dots
    for (let i = 0; i < this.dots.length; i++) {
      const dot = this.dots[i];
      const isSelected = this.selected.includes(i);

      if (isSelected) {
        ctx.beginPath();
        ctx.arc(dot.x, dot.y, this.DOT_R + 10, 0, Math.PI * 2);
        ctx.fillStyle = glowColor;
        ctx.fill();

        ctx.beginPath();
        ctx.arc(dot.x, dot.y, this.DOT_R + 4, 0, Math.PI * 2);
        ctx.strokeStyle = accentColor;
        ctx.lineWidth = 1.5;
        ctx.globalAlpha = 0.5;
        ctx.stroke();
        ctx.globalAlpha = 1;
      }

      ctx.beginPath();
      ctx.arc(dot.x, dot.y, this.DOT_R, 0, Math.PI * 2);
      ctx.fillStyle = isSelected ? accentColor : this.DIM;
      ctx.fill();
    }

    // Boucle de rendu active uniquement pendant le dessin pour ne pas consommer du CPU inutilement.
    if (this.drawing) {
      this.animFrame = requestAnimationFrame(() => this.render());
    } else {
      this.animFrame = null;
    }
  }

  // Convertit les coordonnees de la souris en coordonnees canvas (gere le cas ou le canvas est redimensionne en CSS).
  private getPos(ev: MouseEvent | Touch): { x: number; y: number } {
    const rect = this.canvasRef.nativeElement.getBoundingClientRect();
    return {
      x: (ev.clientX - rect.left) * (this.size / rect.width),
      y: (ev.clientY - rect.top) * (this.size / rect.height)
    };
  }

  // Retourne l'index du premier point non selectionne dans le rayon HIT_R, ou -1.
  private hitTest(x: number, y: number): number {
    for (let i = 0; i < this.dots.length; i++) {
      if (this.selected.includes(i)) continue;
      if (Math.hypot(x - this.dots[i].x, y - this.dots[i].y) < this.HIT_R) return i;
    }
    return -1;
  }

  onStart(ev: MouseEvent) {
    ev.preventDefault();
    if (this.animFrame !== null) cancelAnimationFrame(this.animFrame);
    this.selected = [];
    this.drawing = true;
    const pos = this.getPos(ev);
    this.mouse = pos;
    const hit = this.hitTest(pos.x, pos.y);
    if (hit >= 0) this.selected.push(hit);
    this.render();
  }

  onMove(ev: MouseEvent) {
    if (!this.drawing) return;
    const pos = this.getPos(ev);
    this.mouse = pos;
    const hit = this.hitTest(pos.x, pos.y);
    if (hit >= 0) this.selected.push(hit);
  }

  onEnd() {
    if (!this.drawing) return;
    this.drawing = false;
    if (this.animFrame !== null) { cancelAnimationFrame(this.animFrame); this.animFrame = null; }
    // Minimum 4 points pour que le schema soit suffisamment complexe.
    if (this.selected.length >= 4) {
      this.patternComplete.emit(this.selected.join(','));
    } else {
      this.selected = [];
    }
    this.render();
  }

  onCancel() {
    if (!this.drawing) return;
    this.drawing = false;
    if (this.animFrame !== null) { cancelAnimationFrame(this.animFrame); this.animFrame = null; }
    this.selected = [];
    this.render();
  }

  // Les evenements touch sont deleguees aux handlers souris pour eviter la duplication de logique.
  onTouchStart(ev: TouchEvent) {
    ev.preventDefault();
    if (ev.touches.length > 0) {
      const t = ev.touches[0];
      this.onStart({ clientX: t.clientX, clientY: t.clientY, preventDefault: () => {} } as unknown as MouseEvent);
    }
  }

  onTouchMove(ev: TouchEvent) {
    ev.preventDefault();
    if (!this.drawing || !ev.touches.length) return;
    const t = ev.touches[0];
    const pos = this.getPos(t);
    this.mouse = pos;
    const hit = this.hitTest(pos.x, pos.y);
    if (hit >= 0) this.selected.push(hit);
  }
}
