import { AsyncPipe, DatePipe, DecimalPipe } from '@angular/common';
import { Component, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { OrderStatus } from '../models/order.model';
import { OrderService } from '../services/order.service';

@Component({
  selector: 'app-orders',
  imports: [AsyncPipe, DatePipe, DecimalPipe, RouterLink],
  templateUrl: './orders.html'
})
export class Orders {
  private orderService = inject(OrderService);
  orders$ = this.orderService.getOrders();

  badge(status: OrderStatus): string {
    switch (status) {
      case 'CREATED': return 'bg-secondary';
      case 'ACTIVATED': return 'bg-primary';
      case 'IN_PREPARATION': return 'bg-info';
      case 'SHIPPED': return 'bg-warning text-dark';
      case 'DELIVERED': return 'bg-success';
      default: return 'bg-danger';
    }
  }
}
