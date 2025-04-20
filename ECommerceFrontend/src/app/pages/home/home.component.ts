import { Component } from '@angular/core';
import { ProductService } from 'src/app/service/product.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css'],
})
export class HomeComponent {
  filteredProducts: any[] = [];

  constructor(private productService: ProductService) {
    this.getProduct();
  }

  getProduct() {
    this.productService.getAllProduct().subscribe({
      next: (response: any) => {
        console.log(response);

        this.filteredProducts = response;
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
  bannerOne = ['../../../assets/banner4.png'];
  bannerTwo = ['../../../assets/banner5.png', '../../../assets/banner6.png'];
  bannerThree = [
    '../../../assets/banner6.png',
    '../../../assets/banner4.png',
    '../../../assets/banner7.png',
  ];
  secondBannerOne = ['../../../assets/banner8.png'];
}
