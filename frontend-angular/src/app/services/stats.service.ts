import { Injectable, NgZone, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { OrderStats } from '../models/order-stats.model';

@Injectable({ providedIn: 'root' })
export class StatsService {
  private zone = inject(NgZone);
  private host = 'http://localhost:8888';

  watch(): Observable<OrderStats> {
    return new Observable<OrderStats>((subscriber) => {
      const source = new EventSource(`${this.host}/stats/orders`);
      source.onmessage = (event) => this.zone.run(() => subscriber.next(JSON.parse(event.data)));
      source.onerror = () => this.zone.run(() => subscriber.error('Connection lost'));
      return () => source.close();
    });
  }
}
