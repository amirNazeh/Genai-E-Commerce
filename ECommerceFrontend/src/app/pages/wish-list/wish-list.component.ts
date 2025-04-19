import { Component } from '@angular/core';
import { ProductService } from 'src/app/service/product.service';

@Component({
  selector: 'app-wish-list',
  templateUrl: './wish-list.component.html',
  styleUrls: ['./wish-list.component.css'],
})
export class WishListComponent {
  wishList: any[] = [];

  constructor(private productService: ProductService) {
    this.getWishList();
  }

  getWishList() {
    this.productService.getAllProduct().subscribe({
      next: (response: any) => {
        console.log(response);
        this.wishList = response;
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
}
