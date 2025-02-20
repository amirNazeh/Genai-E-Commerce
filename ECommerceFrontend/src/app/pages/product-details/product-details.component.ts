import { Component } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CartService } from 'src/app/service/cart.service';
import { ProductService } from 'src/app/service/product.service';
import { Location } from '@angular/common';
import { ReviewService } from 'src/app/service/review.service';

@Component({
  selector: 'app-product-details',
  templateUrl: './product-details.component.html',
  styleUrls: ['./product-details.component.css'],
})
export class ProductDetailsComponent {
  selectedSize: number = 0;
  selectedColor: any;
  productId: string | null = null;
  colorId: any;
  productItem: any;
  colorItem: any;
  cartList: any;

  constructor(
    private route: ActivatedRoute,
    private productService: ProductService,
    private cartService: CartService,
    private router: Router,
    private rewiew: ReviewService,
    private location: Location
  ) {}
  images = [
    'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRcAsz2YVzSmSJhQaQ0GVV-GpVX4kYlutL-lg&s',

    'https://m.media-amazon.com/images/I/31TnppygRvL._AC_.jpg',

    'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQub9DPVYNSjBqFk9Upl_RKk9DeLohSKmgqaw&s',

    'https://qafelh.com/storage/2022/10/Dingtalk_20231104111621-large.webp',

    'https://m.media-amazon.com/images/I/41u9QYSoA-L._AC_.jpg',

    'https://qafelh.com/storage/2022/10/Dingtalk_20231104111621-large.webp',

    'https://m.media-amazon.com/images/I/31TnppygRvL._AC_.jpg',
  ];
  colors = [
    'red',
    'blue',
    'green',
    'yellow',
    'orange',
    'purple',
    'pink',
    'cyan',
    'teal',
    'magenta',
    'lime',
    'brown',
    'black',
    'white',
    'gray',
    'gold',
    'silver',
    'maroon',
    'navy',
    'olive',
  ];

  sizes = [30, 35, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50];
  responsiveOptions = [
    {
      breakpoint: '1024px',
      numVisible: 5,
      columns: 5,
    },
    {
      breakpoint: '600px',
      numVisible: 4,
      columns: 4,
    },
  ];

  ngOnInit(): void {
    this.route.paramMap.subscribe((params) => {
      this.productId = params.get('id');

      this.getProduct(this.productId);
    });
    this.route.paramMap.subscribe((params) => {
      this.colorId = params.get('variantId');

      this.getProductColor();
    });

    this.getAllCartItem();
  }

  getProduct(id: any) {
    this.productService.getProductById(id).subscribe({
      next: (response) => {
        console.log(response);
        this.productItem = response;
        this.getProductColor();
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  getProductColor() {
    this.selectedSize = 0;
    this.colorItem = this.productItem.productColors.find(
      (variant: any) => variant?.colorId === this.colorId
    );

    if (!this.colorItem) {
      this.colorItem = this.productItem.colorId.find(
        (variant: any) => variant.isMain
      );
    }
  }

  changeProductVariant(newVariantId: string) {
    this.router.navigate(['productDetails', this.productId, newVariantId]);
  }
  getAllCartItem() {
    this.cartService.getAllCartItem().subscribe({
      next: (response) => {
        console.log(response?.productVariants);
        this.cartList = response?.productVariants;
      },
    });
  }
  addToCart(id: string) {
    this.cartService.addCartItem(id).subscribe({
      next: (respose) => {
        console.log(respose);
        this.getAllCartItem();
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
        this.getAllCartItem();
      },
      error: (error) => {
        console.log(error);
      },
    });
  }
  isInCart(colorId: string): boolean {
    return this.cartList?.some((item: any) => item?.colorId === colorId);
  }
  //add review
  submitReview(data: any) {
    console.log(data);
    const reviewData = {
      productId: this.productItem.productId,
      userId: window.localStorage.getItem('userId'),
      review: data?.value?.review,
      rating: data?.value?.rating,
    };
    console.log(reviewData);
    // this.rewiew.addAndUpdateReview(data).subscribe({
    //   next: () => {},
    // });
  }
}
