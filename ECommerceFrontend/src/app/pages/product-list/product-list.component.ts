import { Component } from '@angular/core';
import { ProductService } from 'src/app/service/product.service';

@Component({
  selector: 'app-product-list',
  templateUrl: './product-list.component.html',
  styleUrls: ['./product-list.component.css'],
})
export class ProductListComponent {
  AllProduct: any[] = [];
  filteredProducts: any[] = [];

  constructor(private productService: ProductService) {

    this.getProduct();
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
}
