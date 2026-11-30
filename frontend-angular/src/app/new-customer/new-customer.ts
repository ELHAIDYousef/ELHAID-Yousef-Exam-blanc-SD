import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { CustomerService } from '../services/customer.service';

@Component({
  selector: 'app-new-customer',
  imports: [ReactiveFormsModule],
  templateUrl: './new-customer.html'
})
export class NewCustomer {
  private fb = inject(FormBuilder);
  private customerService = inject(CustomerService);
  private router = inject(Router);
  protected id = inject(ActivatedRoute).snapshot.paramMap.get('id');

  error = signal('');
  form = this.fb.nonNullable.group({
    name: ['', Validators.required],
    address: [''],
    email: ['', [Validators.required, Validators.email]],
    phone: ['']
  });

  constructor() {
    if (this.id) {
      this.customerService.getCustomer(this.id).subscribe((customer) => this.form.patchValue(customer));
    }
  }

  save() {
    if (this.form.invalid) return;
    const request = this.id
      ? this.customerService.updateCustomer(this.id, this.form.getRawValue())
      : this.customerService.createCustomer(this.form.getRawValue());
    request.subscribe({
      next: () => this.router.navigateByUrl('/customers'),
      error: (e) => this.error.set(typeof e.error === 'string' ? e.error : e.message)
    });
  }
}
