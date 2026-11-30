import { Customer } from './customer.model';
import { Product } from './product.model';

export type OrderStatus = 'CREATED' | 'ACTIVATED' | 'CANCELLED' | 'IN_PREPARATION' | 'SHIPPED' | 'DELIVERED';

export interface OrderLine {
  id: string;
  productId: string;
  quantity: number;
  unitPrice: number;
  discount: number;
  product?: Product;
}

export interface Order {
  id: string;
  customerId: string;
  orderDate: string;
  deliveryDate: string;
  deliveryAddress: string;
  status: OrderStatus;
  lines: OrderLine[];
  customer?: Customer;
  total: number;
}
