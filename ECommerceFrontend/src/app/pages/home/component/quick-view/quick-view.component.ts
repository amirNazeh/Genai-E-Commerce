import {
  Component,
  EventEmitter,
  Input,
  Output,
  SimpleChanges,
} from '@angular/core';
import { CartService } from 'src/app/service/cart.service';
import { ImageService } from 'src/app/service/image.service';

@Component({
  selector: 'app-quick-view',
  templateUrl: './quick-view.component.html',
  styleUrls: ['./quick-view.component.css'],
})
export class QuickViewComponent {
  @Input() product: any;
  @Input() colorId: any;
  @Input() isOpen: boolean = false;
  @Output() close = new EventEmitter<void>();

  colorItem: any;
  selectedSize: number = 0;
  cartList: any;
  constructor(
    private cartService: CartService,
    private imageService: ImageService
  ) {}
  ngOnInit() {
    console.log(this.product);

    this.getAllCartItem();
  }
  ngOnChanges(changes: SimpleChanges) {
    if (changes['product'] || changes['colorId']) {
      this.getProductColor();
    }
  }
  getProductColor() {
    this.selectedSize = this.selectedSize || 0;
    this.colorItem = this.product.productColors.find(
      (variant: any) => variant?.colorId === this.colorId
    );

    if (!this.colorItem) {
      this.colorItem = this.product.colorId.find(
        (variant: any) => variant.isMain
      );
    }
    console.log(this.colorItem);
  }

  changeProductColor(id: any) {
    this.colorItem = this.product?.productColors.find(
      (variant: any) => variant?.colorId === id
    );
  }
  closeDialog() {
    this.close.emit();
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
  }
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
}
