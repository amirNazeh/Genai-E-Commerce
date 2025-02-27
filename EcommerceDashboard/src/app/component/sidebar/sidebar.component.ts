import { Component, EventEmitter, Output } from '@angular/core';

@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.css'],
})
export class SidebarComponent {
  visible: boolean = true;
  isMini = false;
  @Output() sidebarToggled = new EventEmitter<boolean>();

  toggleSidebar() {
    this.isMini = !this.isMini;

    this.sidebarToggled.emit(this.isMini);
  }

  menuItems = [
    {
      label: 'All Products',
      icon: 'pi pi-shopping-bag',
      route: '/product-Table',
    },
    { label: 'Add Product', icon: 'pi pi-plus', route: '/product-From' },
    { label: 'Categories', icon: 'bi bi-card-checklist', route: '/categories' },
    { label: 'Shippings', icon: 'pi pi-truck', route: '/shipping' },
  ];
}
