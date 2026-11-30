import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Category } from '../models/category.model';
import { Product, ProductState } from '../models/product.model';

@Injectable({ providedIn: 'root' })
export class InventoryService {
  private http = inject(HttpClient);
  private host = 'http://localhost:8888';

  getCategories(): Observable<Category[]> {
    return this.http.get<Category[]>(`${this.host}/query/categories`);
  }

  createCategory(category: Category): Observable<string> {
    return this.http.post(`${this.host}/commands/categories/create`, category, { responseType: 'text' });
  }

  getProducts(): Observable<Product[]> {
    return this.http.get<Product[]>(`${this.host}/query/products`);
  }

  createProduct(product: { name: string; price: number; stockQuantity: number; categoryId: string }): Observable<string> {
    return this.http.post(`${this.host}/commands/products/create`, product, { responseType: 'text' });
  }

  updatePrice(id: string, price: number): Observable<string> {
    return this.http.put(`${this.host}/commands/products/updatePrice/${id}`, { price }, { responseType: 'text' });
  }

  addStock(id: string, quantity: number): Observable<string> {
    return this.http.put(`${this.host}/commands/products/addStock/${id}`, { quantity }, { responseType: 'text' });
  }

  updateState(id: string, state: ProductState): Observable<string> {
    return this.http.put(`${this.host}/commands/products/updateState/${id}`, { state }, { responseType: 'text' });
  }
}
