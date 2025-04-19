import { Component } from '@angular/core';
import { GoogleAnalyticsService } from 'ngx-google-analytics';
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
    private categoryService: CategoryService,
    private gaService: GoogleAnalyticsService
  ) {
    this.cartService.cartCount$.subscribe((count) => {
      this.cartItemCount = count.length;
    });
    this.getCategory();
  }
  ngOnInit(): void {
    this.buildMenuItems();
  }
  getCategory() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        console.log(response);
        this.categoryList = response;
        this.buildMenuItems();
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
  trackClick(label: string) {
    this.gaService.pageView(label);
  }
  buildMenuItems() {
    this.menuItems = [
      {
        label: 'Home',
        routerLink: '/',
        routerLinkActiveOptions: { exact: true },
        command: () => this.trackClick('click test'),
      },

      {
        label: 'Shop',
        items: this.categoryList.map((category: any) => ({
          label: category.name,
          routerLink: '/product-list',
          queryParams: { category: category.name },
        })),
      },
      {
        label: 'About',

        routerLink: '/about',
      },
      {
        label: 'Blog',

        routerLink: '/blog',
      },
      {
        label: 'Contact',

        routerLink: '/contact',
      },
      {
        label: 'Pages',

        routerLink: '/pages',
      },
    ];
  }
}
