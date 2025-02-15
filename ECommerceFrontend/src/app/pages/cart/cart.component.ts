import { Component } from '@angular/core';
import { CartService } from 'src/app/service/cart.service';
import { deleteDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css'],
})
export class CartComponent {
  cartList: any;
  constructor(private cartService: CartService) {
    this.getAllCartItem();
  }
  getAllCartItem() {
    this.cartService.getAllCartItem().subscribe({
      next: (response) => {
        console.log(response);
        console.log(response?.productVariants);
        this.cartList = response?.productVariants;
      },
    });
  }
  removeFromCart(id: string) {
    deleteDialog('You want to delete product from the cart').then((result) => {
      if (result.isConfirmed) {
        this.cartService.deleteCartItem(id).subscribe({
          next: (respose) => {
            console.log(respose);
            this.getAllCartItem();
          },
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
