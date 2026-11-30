import { Routes } from '@angular/router';
import { authGuard } from './guards/auth.guard';
import { Categories } from './categories/categories';
import { Customers } from './customers/customers';
import { NewCustomer } from './new-customer/new-customer';
import { NewOrder } from './new-order/new-order';
import { NewProduct } from './new-product/new-product';
import { OrderDetails } from './order-details/order-details';
import { Orders } from './orders/orders';
import { Products } from './products/products';
import { Stats } from './stats/stats';

export const routes: Routes = [
  { path: 'customers', component: Customers },
  { path: 'customers/new', component: NewCustomer, canActivate: [authGuard], data: { roles: ['ADMIN'] } },
  { path: 'customers/:id/edit', component: NewCustomer, canActivate: [authGuard], data: { roles: ['ADMIN'] } },
  { path: 'categories', component: Categories, canActivate: [authGuard], data: { roles: ['ADMIN'] } },
  { path: 'products', component: Products },
  { path: 'products/new', component: NewProduct, canActivate: [authGuard], data: { roles: ['ADMIN'] } },
  { path: 'orders', component: Orders },
  { path: 'orders/new', component: NewOrder },
  { path: 'orders/:id', component: OrderDetails },
  { path: 'stats', component: Stats, canActivate: [authGuard] },
  { path: '', redirectTo: 'orders', pathMatch: 'full' }
];
