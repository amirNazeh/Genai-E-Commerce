import {
  Component,
  ElementRef,
  QueryList,
  ViewChild,
  ViewChildren,
} from '@angular/core';
import { MenuItem } from 'primeng/api/menuitem';
import { CartService } from 'src/app/service/cart.service';
import { CategoryService } from 'src/app/service/category.service';

@Component({
  selector: 'app-headr',
  templateUrl: './headr.component.html',
  styleUrls: ['./headr.component.css'],
})
export class HeadrComponent {
  cartItemCount: any = 0;
  categoryList: any = [];
  menuItems: MenuItem[] = [];
  constructor(
    private cartService: CartService,
    private categoryService: CategoryService
  ) {
    this.cartService.cartCount$.subscribe((count) => {
      this.cartItemCount = count.length;
    });
    this.getCategory();
  }

  getCategory() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        console.log(response);
        this.categoryList = response;
        this.buildMenu();
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
  buildMenu() {
    this.menuItems = [
      {
        label: 'Home',
        routerLink: '/',
        routerLinkActiveOptions: { exact: true },
      },
      {
        label: 'Profile',
        routerLink: '/profile',
      },
      {
        label: 'Categories',
        items: this.categoryList.map((category: any) => ({
          label: category.name,
          routerLink: '/product-list',
          queryParams: { category: category.name },
        })),
      },
      {
        label: 'Cart',
        icon: 'pi pi-shopping-cart',
        routerLink: '/cart',
        badge: this.cartItemCount.toString(),
        badgeStyleClass: 'custom-badge',
      },
    ];
  }
}
