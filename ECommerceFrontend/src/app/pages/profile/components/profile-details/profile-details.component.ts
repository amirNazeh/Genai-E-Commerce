import { Component } from '@angular/core';
import { FormGroup, FormBuilder, Validators } from '@angular/forms';

@Component({
  selector: 'app-profile-details',
  templateUrl: './profile-details.component.html',
  styleUrls: ['./profile-details.component.css'],
})
export class ProfileDetailsComponent {
  profileForm: FormGroup;
  countries: string[] = [
    'United States',
    'Canada',
    'United Kingdom',
    'Australia',
    'Germany',
    'France',
    'Japan',
    'India',
  ];
  states: string[] = [
    'Alabama',
    'Alaska',
    'Arizona',
    'Arkansas',
    'California',
    'Colorado',
    'Connecticut',
    'Delaware',
    'Florida',
    'Georgia',
  ];

  constructor(private fb: FormBuilder) {
    this.profileForm = this.fb.group({
      fullName: ['Sarah Adham', Validators.required],
      mobileNumber: ['', Validators.required],
      gender: ['', Validators.required],
      country: ['', Validators.required],
      email: ['sarah@example.com', [Validators.required, Validators.email]],
      newPassword: [''],
      addressLine1: ['', Validators.required],

      city: ['', Validators.required],
      state: ['', Validators.required],
    });
  }
  onSubmit(): void {
    if (this.profileForm.valid) {
      console.log('Form submitted:', this.profileForm.value); // Here you would typically send the data to your backend
    } else {
      Object.keys(this.profileForm.controls).forEach((key) => {
        const control = this.profileForm.get(key);
        control?.markAsTouched();
      });
    }
  }
}
