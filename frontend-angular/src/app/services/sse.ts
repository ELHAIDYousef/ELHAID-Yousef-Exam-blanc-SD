import { NgZone } from '@angular/core';
import { Observable } from 'rxjs';
import Keycloak from 'keycloak-js';

export function sse<T>(url: string, keycloak: Keycloak, zone: NgZone): Observable<T> {
  return new Observable<T>((subscriber) => {
    const controller = new AbortController();
    (async () => {
      try {
        await keycloak.updateToken(30);
        const response = await fetch(url, {
          headers: { Authorization: `Bearer ${keycloak.token}`, Accept: 'text/event-stream' },
          signal: controller.signal
        });
        if (!response.ok || !response.body) {
          throw new Error('HTTP ' + response.status);
        }
        const reader = response.body.getReader();
        const decoder = new TextDecoder();
        let buffer = '';
        while (true) {
          const { done, value } = await reader.read();
          if (done) break;
          buffer += decoder.decode(value, { stream: true });
          let index = buffer.indexOf('\n\n');
          while (index >= 0) {
            const block = buffer.slice(0, index);
            buffer = buffer.slice(index + 2);
            const data = block
              .split('\n')
              .filter((line) => line.startsWith('data:'))
              .map((line) => line.slice(5).trim())
              .join('');
            if (data) zone.run(() => subscriber.next(JSON.parse(data)));
            index = buffer.indexOf('\n\n');
          }
        }
        zone.run(() => subscriber.complete());
      } catch (e) {
        if (!controller.signal.aborted) zone.run(() => subscriber.error(e));
      }
    })();
    return () => controller.abort();
  });
}
