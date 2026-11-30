import { AsyncPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { InventoryService } from '../services/inventory.service';

@Component({
  selector: 'app-categories',
  imports: [AsyncPipe, ReactiveFormsModule],
  templateUrl: './categories.html'
})
export class Categories {
  private fb = inject(FormBuilder);
  private inventoryService = inject(InventoryService);

  categories$ = this.inventoryService.getCategories();
  error = signal('');
  form = this.fb.nonNullable.group({
    name: ['', Validators.required],
    description: ['']
  });

  save() {
    if (this.form.invalid) return;
    this.inventoryService.createCategory(this.form.getRawValue()).subscribe({
      next: () => {
        this.form.reset();
        this.error.set('');
        setTimeout(() => (this.categories$ = this.inventoryService.getCategories()), 500);
      },
      error: (e) => this.error.set(typeof e.error === 'string' ? e.error : e.message)
    });
  }
}
