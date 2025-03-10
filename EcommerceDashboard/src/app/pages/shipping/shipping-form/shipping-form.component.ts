import { Component } from '@angular/core';
import { FormGroup, FormBuilder, FormArray, Validators } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { ShippingService } from 'src/app/service/shipping.service';
import { saveChangeDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-shipping-form',
  templateUrl: './shipping-form.component.html',
  styleUrls: ['./shipping-form.component.css'],
})
export class ShippingFormComponent {
  shippingForm: FormGroup;
  shippingId: any;
  governorates = [
    'Cairo',
    'Giza',
    'Alexandria',
    'Qalyubia',
    'Monufia',
    'Beheira',
    'Gharbia',
    'Dakahlia',
    'Kafr El-Sheikh',
    'Sharqia',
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

  constructor(
    private fb: FormBuilder,
    private shippingService: ShippingService,
    private route: ActivatedRoute
  ) {
    this.shippingId = this.route.snapshot.paramMap.get('id');
    if (this.shippingId) {
      this.getShippingById();
    } else {
    }
    this.shippingForm = this.fb.group({
      name: [
        '',
        [
          Validators.required,
          Validators.minLength(3),
          Validators.pattern(/^(?!\d+$).+/),
        ],
      ],
      governorates: this.fb.array([]),
    });
    this.initializeForm();
  }

  get shippingGovernorates(): FormArray {
    return this.shippingForm.get('governorates') as FormArray;
  }

  initializeForm() {
    this.governorates.forEach((gov) => {
      this.shippingGovernorates.push(
        this.fb.group({
          name: [gov],
          cost: ['', Validators.pattern(/^\d+(\.\d+)?$/)],
          time: ['', Validators.pattern(/^\d+(\.\d+)?$/)],
        })
      );
    });
  }
  addShipping() {
    const formData = {
      ...this.shippingForm.value,
      governorates: this.shippingForm.value.governorates.map((gov: any) => ({
        ...gov,
        cost: gov.cost || 0,
        time: gov.time || '0',
      })),
    };
    this.shippingService.addShipping(formData).subscribe({
      next: () => {
        this.shippingForm.reset({
          name: '',
          governorates: this.governorates.map((gov) => ({
            name: gov,
            cost: '',
            time: '',
          })),
        });
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  updateShipping() {
    const formData = {
      ...this.shippingForm.value,
      governorates: this.shippingForm.value.governorates.map((gov: any) => ({
        ...gov,
        cost: gov.cost || 0,
        time: gov.time || '0',
      })),
    };
    saveChangeDialog().then((result) => {
      if (result.isConfirmed) {
        this.shippingService.updateShipping(formData).subscribe({
          next: () => {
            this.getShippingById();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }

  submitForm() {
    if (this.shippingForm.invalid) {
      this.shippingForm.markAllAsTouched();
      return;
    } else if (this.shippingForm.valid) {
      if (this.shippingId) {
        this.updateShipping();
      } else {
        console.log(this.shippingForm.valid);
        this.addShipping();
      }
    }
  }

  getShippingById() {
    this.shippingService.getShippingByID(this.shippingId).subscribe({
      next: (response) => {
        this.generateForm(response);
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  generateForm(data: any) {
    const formControls: any = {};

    Object.keys(data).forEach((key) => {
      if (Array.isArray(data[key])) {
        formControls[key] = this.fb.array(
          data[key].map((item: any) => this.fb.group(item))
        );
      } else {
        formControls[key] = this.fb.control(data[key]);
      }
    });

    this.shippingForm = this.fb.group(formControls);
  }
}
