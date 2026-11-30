import { DatePipe, DecimalPipe } from '@angular/common';
import { Component, DestroyRef, computed, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { Order, OrderStatus } from '../models/order.model';
import { OrderService } from '../services/order.service';

@Component({
  selector: 'app-order-details',
  imports: [DatePipe, DecimalPipe, RouterLink],
  templateUrl: './order-details.html'
})
export class OrderDetails {
  private orderService = inject(OrderService);
  private destroyRef = inject(DestroyRef);
  private id = inject(ActivatedRoute).snapshot.paramMap.get('id')!;

  order = signal<Order | null>(null);
  error = signal('');
  live = signal(false);

  nextStatus = computed<OrderStatus | null>(() => {
    switch (this.order()?.status) {
      case 'ACTIVATED': return 'IN_PREPARATION';
      case 'IN_PREPARATION': return 'SHIPPED';
      case 'SHIPPED': return 'DELIVERED';
      default: return null;
    }
  });

  canCancel = computed(() => ['CREATED', 'ACTIVATED'].includes(this.order()?.status ?? ''));

  constructor() {
    this.orderService
      .watch(this.id)
      .pipe(takeUntilDestroyed(this.destroyRef))
      .subscribe({
        next: (order) => {
          this.order.set(order);
          this.live.set(true);
        },
        error: () => this.live.set(false)
      });
  }

  activate() {
    this.run(this.orderService.activate(this.id));
  }

  changeStatus(status: OrderStatus) {
    this.run(this.orderService.updateStatus(this.id, status));
  }

  removeLine(lineId: string) {
    this.run(this.orderService.removeLine(this.id, lineId));
  }

  private run(request: ReturnType<OrderService['activate']>) {
    this.error.set('');
    request.subscribe({
      error: (e) => this.error.set(typeof e.error === 'string' ? e.error : e.message)
    });
  }
}
