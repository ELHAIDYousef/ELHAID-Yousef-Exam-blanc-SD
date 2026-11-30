import { Injectable, NgZone, inject } from '@angular/core';
import { Observable } from 'rxjs';
import Keycloak from 'keycloak-js';
import { OrderStats } from '../models/order-stats.model';
import { sse } from './sse';

@Injectable({ providedIn: 'root' })
export class StatsService {
  private zone = inject(NgZone);
  private keycloak = inject(Keycloak);
  private host = 'http://localhost:8888';

  watch(): Observable<OrderStats> {
    return sse<OrderStats>(`${this.host}/stats/orders`, this.keycloak, this.zone);
  }
}
