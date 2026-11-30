import { HttpClient } from '@angular/common/http';
import { Injectable, NgZone, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Order, OrderStatus } from '../models/order.model';

@Injectable({ providedIn: 'root' })
export class OrderService {
  private http = inject(HttpClient);
  private zone = inject(NgZone);
  private host = 'http://localhost:8888';

  getOrders(): Observable<Order[]> {
    return this.http.get<Order[]>(`${this.host}/query/orders`);
  }

  getOrder(id: string): Observable<Order> {
    return this.http.get<Order>(`${this.host}/query/orders/${id}`);
  }

  createOrder(order: { customerId: string; deliveryDate: string; deliveryAddress: string }): Observable<string> {
    return this.http.post(`${this.host}/commands/orders/create`, order, { responseType: 'text' });
  }

  addLine(id: string, line: { productId: string; quantity: number; unitPrice: number; discount: number }): Observable<string> {
    return this.http.put(`${this.host}/commands/orders/addLine/${id}`, line, { responseType: 'text' });
  }

  removeLine(id: string, lineId: string): Observable<string> {
    return this.http.delete(`${this.host}/commands/orders/removeLine/${id}/${lineId}`, { responseType: 'text' });
  }

  activate(id: string): Observable<string> {
    return this.http.put(`${this.host}/commands/orders/activate/${id}`, {}, { responseType: 'text' });
  }

  updateStatus(id: string, status: OrderStatus): Observable<string> {
    return this.http.put(`${this.host}/commands/orders/updateStatus/${id}`, { status }, { responseType: 'text' });
  }

  watch(id: string): Observable<Order> {
    return new Observable<Order>((subscriber) => {
      const source = new EventSource(`${this.host}/query/orders/watch/${id}`);
      source.onmessage = (event) => this.zone.run(() => subscriber.next(JSON.parse(event.data)));
      source.onerror = () => this.zone.run(() => subscriber.error('Connection lost'));
      return () => source.close();
    });
  }
}
