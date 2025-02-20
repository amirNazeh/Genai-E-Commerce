import { Component, ElementRef, ViewChild } from '@angular/core';

@Component({
  selector: 'app-headr',
  templateUrl: './headr.component.html',
  styleUrls: ['./headr.component.css'],
})
export class HeadrComponent {
  @ViewChild('header') header!: ElementRef;

  tabs = [
    { name: 'home', route: '/' },
    { name: 'Cart', route: '/cart' },
  ];
  closeNavbar(): void {
    this.header.nativeElement.classList.add('d-none');
  }
}
