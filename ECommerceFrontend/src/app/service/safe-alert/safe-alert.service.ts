// src/app/services/safe-alert.service.ts
import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';

@Injectable({
  providedIn: 'root',
})
export class SafeAlertService {
  constructor(@Inject(PLATFORM_ID) private platformId: Object) {}

  async show(options: any) {
    if (isPlatformBrowser(this.platformId)) {
      const Swal = (await import('sweetalert2')).default;
      await Swal.fire(options);
    }
  }

  async showLoading(options: any) {
    if (isPlatformBrowser(this.platformId)) {
      const Swal = (await import('sweetalert2')).default;
      await Swal.fire(options);
      Swal.showLoading();
    }
  }

  async closeIfLoading() {
    if (isPlatformBrowser(this.platformId)) {
      const Swal = (await import('sweetalert2')).default;
      if (Swal.isLoading()) Swal.close();
    }
  }
}
