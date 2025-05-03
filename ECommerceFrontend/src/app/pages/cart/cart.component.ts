import { Component } from '@angular/core';
import { CartService } from 'src/app/service/cart.service';
import { deleteDialog } from 'src/app/shared/dialog';
import { ImageService } from 'src/app/service/image.service';
@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css'],
})
export class CartComponent {
  cartList: any;
  constructor(
    private cartService: CartService,
    private imageService: ImageService
  ) {
    this.getAllCartItem();
  }
  getAllCartItem() {
    this.cartService.cartCount$.subscribe((count) => {
      console.log(count);
      this.cartList = count;
    });
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
  }
  removeFromCart(id: string) {
    deleteDialog('You want to delete product from the cart').then((result) => {
      if (result.isConfirmed) {
        this.cartService.deleteCartItem(id).subscribe({
          next: (respose) => {},
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }
  getTotalPrice(): number {
    return this.cartList?.reduce(
      (total: any, product: any) => total + product.sizes[0]?.price,
      0
    );
  }

  cartItems = [
    {
      id: 1,
      name: 'T-shirt',
      size: 'Large',
      color: 'White',
      price: 145,
      quantity: 1,
      image: './assets/t-shirt.png',
    },
    {
      id: 2,
      name: 'T-shirt',
      size: 'Large',
      color: 'White',
      price: 145,
      quantity: 1,
      image: './assets/t-shirt.png',
    },
    {
      id: 3,
      name: 'T-shirt',
      size: 'Large',
      color: 'White',
      price: 145,
      quantity: 1,
      image: './assets/t-shirt.png',
    },
  ];

  promoCode = '';

  get subtotal(): number {
    return this.cartItems.reduce(
      (total, item) => total + item.price * item.quantity,
      0
    );
  }

  get discount(): number {
    return Math.round(this.subtotal * 0.2);
  }

  get deliveryFee(): number {
    return 15;
  }

  get total(): number {
    return this.subtotal - this.discount + this.deliveryFee;
  }

  decreaseQuantity(item: any): void {
    if (item.quantity > 1) {
      item.quantity--;
    }
  }

  increaseQuantity(item: any): void {
    item.quantity++;
  }

  removeItem(itemId: number): void {
    this.cartItems = this.cartItems.filter((item) => item.id !== itemId);
  }

  addToFavorites(itemId: number): void {}

  applyPromoCode(): void {}

  goToCheckout(): void {}
}
