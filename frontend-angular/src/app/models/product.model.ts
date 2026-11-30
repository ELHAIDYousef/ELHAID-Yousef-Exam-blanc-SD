import { Category } from './category.model';

export type ProductState = 'AVAILABLE' | 'OUT_OF_STOCK' | 'IN_PRODUCTION' | 'DISCONTINUED';

export interface Product {
  id: string;
  name: string;
  price: number;
  stockQuantity: number;
  state: ProductState;
  category?: Category;
}
