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
  constructor(private cartService: CartService,private imageService:ImageService) {
    this.getAllCartItem();
  }
  getAllCartItem() {
    this.cartService.cartCount$.subscribe((count) => {
      console.log(count);
      this.cartList = count;
    });
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl)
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
}
