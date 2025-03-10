import { Component, Input } from '@angular/core';
import { CartService } from 'src/app/service/cart.service';

@Component({
  selector: 'app-product-card',
  templateUrl: './product-card.component.html',
  styleUrls: ['./product-card.component.css'],
})
export class ProductCardComponent {
  @Input() product: any;

  isQuickViewOpen = false;
  selectedProduct: any = null;
  selectedColorId: any = null;
  cartList: any;
  constructor(private cartService: CartService) {
    this.getAllCartItem();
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
  openQuickView(product: any, colorId: any) {
    console.log(product);
    this.selectedProduct = product;
    this.selectedColorId = colorId;
    this.isQuickViewOpen = true;
  }
  closeQuickView() {
    this.isQuickViewOpen = false;
  }
}
