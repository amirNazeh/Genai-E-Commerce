import { Component } from '@angular/core';

@Component({
  selector: 'app-order-history',
  templateUrl: './order-history.component.html',
  styleUrls: ['./order-history.component.css'],
})
export class OrderHistoryComponent {
  orders = [
    {
      productName: 'Evening Dress',
      image: './assets/t-shirt.png',
      orderNumber: '12346',
      date: 'April 28, 2025',
      fullDate: 'July 10, 2025',
      fullOrderNo: '514241241241',
      orderStatus: 'New',
      packages: 1,
      items: 1,
      shippingAddress: 'Cairo, Nasr City',
      payment: 'Credit Card No:2522 2322 5455 2566',
      subtotal: 565,
      discount: 13,
      delivery: 15,
      total: 467,
      status: 'Delivered',
    },
    {
      productName: 'Cotton Blend Sweater',
      image: './assets/t-shirt.png',
      orderNumber: '12345',
      date: 'May 1, 2025',
      status: 'Processing',
      statusClass: 'bg-blue-100 text-blue-800',
      fullDate: '',
      fullOrderNo: '',
      orderStatus: 'warning',
      packages: 0,
      items: 0,
      shippingAddress: '',
      payment: '',
      subtotal: 0,
      discount: 0,
      delivery: 0,
      total: 0,
    },
  ];
}
