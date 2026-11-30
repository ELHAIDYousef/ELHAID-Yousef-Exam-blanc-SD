import { Routes } from '@angular/router';
import { Categories } from './categories/categories';
import { Customers } from './customers/customers';
import { NewCustomer } from './new-customer/new-customer';
import { NewProduct } from './new-product/new-product';
import { Orders } from './orders/orders';
import { Products } from './products/products';

export const routes: Routes = [
  { path: 'customers', component: Customers },
  { path: 'customers/new', component: NewCustomer },
  { path: 'customers/:id/edit', component: NewCustomer },
  { path: 'categories', component: Categories },
  { path: 'products', component: Products },
  { path: 'products/new', component: NewProduct },
  { path: 'orders', component: Orders },
  { path: '', redirectTo: 'orders', pathMatch: 'full' }
];
