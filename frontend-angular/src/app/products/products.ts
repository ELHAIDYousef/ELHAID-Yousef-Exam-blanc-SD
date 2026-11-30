import { AsyncPipe, DecimalPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Product, ProductState } from '../models/product.model';
import { InventoryService } from '../services/inventory.service';

@Component({
  selector: 'app-products',
  imports: [AsyncPipe, DecimalPipe, RouterLink],
  templateUrl: './products.html'
})
export class Products {
  private inventoryService = inject(InventoryService);

  products$ = this.inventoryService.getProducts();
  error = signal('');
  states: ProductState[] = ['AVAILABLE', 'OUT_OF_STOCK', 'IN_PRODUCTION', 'DISCONTINUED'];

  addStock(product: Product, quantity: string) {
    this.run(this.inventoryService.addStock(product.id, +quantity));
  }

  updatePrice(product: Product, price: string) {
    this.run(this.inventoryService.updatePrice(product.id, +price));
  }

  updateState(product: Product, state: string) {
    this.run(this.inventoryService.updateState(product.id, state as ProductState));
  }

  private run(request: ReturnType<InventoryService['addStock']>) {
    request.subscribe({
      next: () => {
        this.error.set('');
        setTimeout(() => (this.products$ = this.inventoryService.getProducts()), 500);
      },
      error: (e) => this.error.set(typeof e.error === 'string' ? e.error : e.message)
    });
  }
}
