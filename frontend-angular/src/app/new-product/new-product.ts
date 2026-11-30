import { AsyncPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { InventoryService } from '../services/inventory.service';

@Component({
  selector: 'app-new-product',
  imports: [AsyncPipe, ReactiveFormsModule],
  templateUrl: './new-product.html'
})
export class NewProduct {
  private fb = inject(FormBuilder);
  private inventoryService = inject(InventoryService);
  private router = inject(Router);

  categories$ = this.inventoryService.getCategories();
  error = signal('');
  form = this.fb.nonNullable.group({
    name: ['', Validators.required],
    price: [0, [Validators.required, Validators.min(0.01)]],
    stockQuantity: [0, [Validators.required, Validators.min(0)]],
    categoryId: ['', Validators.required]
  });

  save() {
    if (this.form.invalid) return;
    this.inventoryService.createProduct(this.form.getRawValue()).subscribe({
      next: () => this.router.navigateByUrl('/products'),
      error: (e) => this.error.set(typeof e.error === 'string' ? e.error : e.message)
    });
  }
}
