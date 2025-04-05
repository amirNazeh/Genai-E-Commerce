import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-carusel-products',
  templateUrl: './carusel-products.component.html',
  styleUrls: ['./carusel-products.component.css'],
})
export class CaruselProductsComponent {
  @Input() products: string[] = [];
  responsiveOptions = [
    { breakpoint: '1200px', numVisible: 6, numScroll: 1 },
    { breakpoint: '992px', numVisible: 4, numScroll: 1 },
    { breakpoint: '768px', numVisible: 3, numScroll: 1 },
    { breakpoint: '576px', numVisible: 2, numScroll: 1 },
  ];
}
