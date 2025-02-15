import { Component } from '@angular/core';
import { ShippingService } from 'src/app/service/shipping.service';
import { deleteDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-shipping',
  templateUrl: './shipping.component.html',
  styleUrls: ['./shipping.component.css'],
})
export class ShippingComponent {
  shippingsList: any;
  dialog = {
    shippingsDialog: false,
  };
  cities: string[] = [
    'Cairo',
    'Giza',
    'Alexandria',
    'Dakahlia',
    'Sharqia',
    'Qalyubia',
    'Gharbia',
    'Menoufia',
    'Beheira',
    'Kafr El Sheikh',
    'Damietta',
    'Port Said',
    'Ismailia',
    'Suez',
    'Fayoum',
    'Beni Suef',
    'Minya',
    'Assiut',
    'Sohag',
    'Qena',
    'Luxor',
    'Aswan',
    'Red Sea',
    'New Valley',
    'Matrouh',
    'North Sinai',
    'South Sinai',
  ];
  constructor(private shippingService: ShippingService) {
    this.getShipping();
  }

  getShipping() {
    this.shippingService.getAllShippings().subscribe({
      next: (response) => {
        this.shippingsList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  addShipping(data: any) {
    console.log(data.value);
    this.shippingService.addShipping(data.value).subscribe({
      next: (res) => {
        this.dialog.shippingsDialog = false;
        data.reset();
        this.getShipping();
      },
      error: (error) => {
        console.log(error);
        this.dialog.shippingsDialog = false;
      },
    });
  }

  deleteShipping(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.shippingService.deleteShipping(id).subscribe({
          next: () => {
            this.getShipping();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }
}
