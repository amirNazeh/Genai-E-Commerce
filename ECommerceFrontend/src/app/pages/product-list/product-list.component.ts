import { Component } from '@angular/core';
import { CartService } from 'src/app/service/cart.service';
import { ProductService } from 'src/app/service/product.service';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.css'],
})
export class ProductListComponent {
  AllProduct: any[] = [];
  filteredProducts: any[] = [];
  isQuickViewOpen = false;
  selectedProduct: any = null;
  selectedColorId: any = null;
  cartList: any;
  constructor(
    private productService: ProductService,
    private cartService: CartService
  ) {
    this.getProduct();
    this.getAllCartItem();
  }

  getProduct() {
    this.productService.getAllProduct().subscribe({
      next: (response: any) => {
        console.log(response);
        this.AllProduct = response;
        this.filteredProducts = response;
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
  openQuickView(product: any, colorId: any) {
    console.log(product);
    this.selectedProduct = product;
    this.selectedColorId = colorId;
    this.isQuickViewOpen = true;
  }
  closeQuickView() {
    this.isQuickViewOpen = false;
  }
  getAllCartItem() {
    this.cartService.cartCount$.subscribe((count) => {
      this.cartList = count;
    });
  }
  addToCart(id: string) {
    this.cartService.addCartItem(id).subscribe({
      next: (respose) => {
        console.log(respose);
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  removeFromCart(id: string) {
    this.cartService.deleteCartItem(id).subscribe({
      next: (respose) => {
        console.log(respose);
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
  isInCart(colorId: string): boolean {
    return this.cartList?.some((item: any) => item?.colorId === colorId);
  }
}
