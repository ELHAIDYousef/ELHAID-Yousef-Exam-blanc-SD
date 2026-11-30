import { AsyncPipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { CustomerService } from '../services/customer.service';
import { InventoryService } from '../services/inventory.service';
import { OrderService } from '../services/order.service';

@Component({
  selector: 'app-new-order',
  imports: [AsyncPipe, ReactiveFormsModule],
  templateUrl: './new-order.html'
})
export class NewOrder {
  private fb = inject(FormBuilder);
  private orderService = inject(OrderService);
  private router = inject(Router);

  customers$ = inject(CustomerService).getCustomers();
  products$ = inject(InventoryService).getProducts();
  error = signal('');

  form = this.fb.nonNullable.group({
    customerId: ['', Validators.required],
    deliveryDate: ['', Validators.required],
    deliveryAddress: ['', Validators.required],
    lines: this.fb.array([this.newLine()])
  });

  get lines() {
    return this.form.controls.lines;
  }

  newLine() {
    return this.fb.nonNullable.group({
      productId: ['', Validators.required],
      quantity: [1, [Validators.required, Validators.min(1)]],
      discount: [0, [Validators.min(0), Validators.max(100)]]
    });
  }

  addLine() {
    this.lines.push(this.newLine());
  }

  removeLine(index: number) {
    this.lines.removeAt(index);
  }

  save() {
    if (this.form.invalid) return;
    const value = this.form.getRawValue();
    this.orderService
      .createOrder({ customerId: value.customerId, deliveryDate: value.deliveryDate, deliveryAddress: value.deliveryAddress })
      .subscribe({
        next: (orderId) => this.saveLines(orderId, value.lines, 0),
        error: (e) => this.fail(e)
      });
  }

  private saveLines(orderId: string, lines: { productId: string; quantity: number; discount: number }[], index: number) {
    if (index >= lines.length) {
      this.router.navigate(['/orders', orderId]);
      return;
    }
    const line = lines[index];
    this.orderService
      .addLine(orderId, { productId: line.productId, quantity: line.quantity, unitPrice: 0, discount: line.discount / 100 })
      .subscribe({
        next: () => this.saveLines(orderId, lines, index + 1),
        error: (e) => {
          this.fail(e);
          this.router.navigate(['/orders', orderId]);
        }
      });
  }

  private fail(e: { error: unknown; message: string }) {
    this.error.set(typeof e.error === 'string' ? e.error : e.message);
  }
}
