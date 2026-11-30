import { DecimalPipe } from '@angular/common';
import { Component, DestroyRef, computed, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { OrderStats } from '../models/order-stats.model';
import { StatsService } from '../services/stats.service';

@Component({
  selector: 'app-stats',
  imports: [DecimalPipe],
  templateUrl: './stats.html'
})
export class Stats {
  private destroyRef = inject(DestroyRef);

  readonly width = 600;
  readonly height = 160;
  readonly maxPoints = 60;

  current = signal<OrderStats>({ count: 0, total: 0, start: '', end: '' });
  counts = signal<number[]>([]);
  totals = signal<number[]>([]);
  live = signal(false);

  countLine = computed(() => this.line(this.counts()));
  totalLine = computed(() => this.line(this.totals()));

  constructor() {
    inject(StatsService)
      .watch()
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: (stats) => {
          this.live.set(true);
          this.current.set(stats);
          this.counts.update((values) => [...values, stats.count].slice(-this.maxPoints));
          this.totals.update((values) => [...values, stats.total].slice(-this.maxPoints));
        },
        error: () => this.live.set(false)
      });
  }

  private line(values: number[]): string {
    const max = Math.max(1, ...values);
    const step = this.width / (this.maxPoints - 1);
    return values
      .map((v, i) => `${(i * step).toFixed(1)},${(this.height - (v / max) * (this.height - 10) - 5).toFixed(1)}`)
      .join(' ');
  }
}
