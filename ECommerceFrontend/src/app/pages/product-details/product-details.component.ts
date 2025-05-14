import { Component, ViewChild } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { CartService } from 'src/app/service/cart.service';
import { ProductService } from 'src/app/service/product.service';
import { Location } from '@angular/common';
import { ReviewService } from 'src/app/service/review.service';
import { NgForm } from '@angular/forms';
import { ImageService } from 'src/app/service/image.service';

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
  productItem: any = '';
  colorItem: any;
  cartList: any;
  userId = window.localStorage.getItem('userId');
  @ViewChild('reviewForm') reviewForm!: NgForm;
  filteredProducts: any[] = [];
  showForm = false;
  constructor(
    private route: ActivatedRoute,
    private productService: ProductService,
    private cartService: CartService,
    private router: Router,
    private rewiew: ReviewService,
    private location: Location,
    private imageService: ImageService
  ) {}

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
  ratings = [
    { stars: 5, count: 2 },
    { stars: 4, count: 0 },
    { stars: 3, count: 0 },
    { stars: 2, count: 0 },
    { stars: 1, count: 0 },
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
    this.getAllProduct();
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
    this.selectedSize = this.selectedSize || 0;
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
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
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

  toggleForm() {
    this.showForm = !this.showForm;
  }
  setReview() {
    this.toggleForm();

    setTimeout(() => {
      const userReview = this.productItem.reviews.find(
        (review: any) => review.user.userId === this.userId
      );

      if (userReview && this.reviewForm) {
        this.reviewForm.setValue({
          review: userReview.review,
          rating: userReview.rating,
        });
      }
    });
  }

  submitReview(data: any) {
    const reviewData = {
      productId: this.productItem.productId,
      userId: this.userId,
      review: data.value.review,
      rating: data.value.rating,
    };
    this.rewiew.addAndUpdateReview(reviewData).subscribe({
      next: () => {
        data.reset();
        this.getProduct(this.productId);
      },
    });
  }

  getAllProduct() {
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
}
