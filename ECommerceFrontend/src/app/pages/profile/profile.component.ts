import { Component } from '@angular/core';
import { CartService } from 'src/app/service/cart.service';
import { ImageService } from 'src/app/service/image.service';

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css'],
})
export class ProfileComponent {
  cartList: any;
  constructor(
    private cartService: CartService,
    private imageService: ImageService
  ) {
    this.getAllCartItem();
  }
  getAllCartItem() {
    this.cartService.cartCount$.subscribe((cartItems) => {
      console.log(cartItems);

      this.cartList = cartItems;
    });
  }

  responsiveOptions = [
    { breakpoint: '1200px', numVisible: 5, numScroll: 1 },
    { breakpoint: '992px', numVisible: 4, numScroll: 1 },
    { breakpoint: '768px', numVisible: 3, numScroll: 1 },
    { breakpoint: '576px', numVisible: 2, numScroll: 1 },
  ];

  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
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
