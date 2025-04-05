import {
  Component,
  ElementRef,
  QueryList,
  ViewChild,
  ViewChildren,
} from '@angular/core';
import { CartService } from 'src/app/service/cart.service';

@Component({
  selector: 'app-headr',
  templateUrl: './headr.component.html',
  styleUrls: ['./headr.component.css'],
})
export class HeadrComponent {
  @ViewChild('menu_icon') menu!: ElementRef;
  @ViewChild('close_icon') close!: ElementRef;
  @ViewChild('header') header!: ElementRef;
  @ViewChildren('tab_item') tabItem!: QueryList<ElementRef>;
  cartItemCount: any = 0;
  constructor(private cartService: CartService) {
    this.cartService.cartCount$.subscribe((count) => {
      this.cartItemCount = count.length;
    });
  }
  tabs = [
    { name: 'Home', route: '/' },
    { name: 'Profile', route: '/profile' },
  ];
  ngAfterViewInit() {
    this.tabItem.forEach((link: any) => {
      link.nativeElement.addEventListener('click', () => {
        this.tabItem.forEach((tab) => {
          tab.nativeElement.classList.remove('active');
        });
        this.header.nativeElement.classList.remove('show');
        link.nativeElement.classList.add('active');
      });
    });
    this.menu.nativeElement.addEventListener('click', () => {
      this.header.nativeElement.classList.add('show');
    });
    this.close.nativeElement.addEventListener('click', () => {
      this.header.nativeElement.classList.remove('show');
    });
  }
}
