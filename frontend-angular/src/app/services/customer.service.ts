import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { Customer } from '../models/customer.model';

@Injectable({ providedIn: 'root' })
export class CustomerService {
  private http = inject(HttpClient);
  private host = 'http://localhost:8888';

  getCustomers(): Observable<Customer[]> {
    return this.http.get<Customer[]>(`${this.host}/query/customers`);
  }

  getCustomer(id: string): Observable<Customer> {
    return this.http.get<Customer>(`${this.host}/query/customers/${id}`);
  }

  createCustomer(customer: Customer): Observable<string> {
    return this.http.post(`${this.host}/commands/customers/create`, customer, { responseType: 'text' });
  }

  updateCustomer(id: string, customer: Customer): Observable<string> {
    return this.http.put(`${this.host}/commands/customers/update/${id}`, customer, { responseType: 'text' });
  }
}
