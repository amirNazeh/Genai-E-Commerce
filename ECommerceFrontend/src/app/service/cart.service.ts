import { HttpClient } from '@angular/common/http';
import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root',
})
export class CartService {
  private apiUrl = environment.apiUrl;
  private isBrowser: boolean;
  userId: string | null = null;

  private cartItems = new BehaviorSubject<any>([]);
  cartCount$ = this.cartItems.asObservable();

  constructor(
    private http: HttpClient,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {
    this.isBrowser = isPlatformBrowser(this.platformId);

    if (this.isBrowser) {
      this.userId = window.localStorage.getItem('userId');
      if (!this.userId) {
        this.creatUser();
      } else {
        this.getAllCartItem();
      }
    }
  }

  creatUser() {
    return this.http.post(`${this.apiUrl}/createUser`, {}).subscribe({
      next: (response: any) => {
        if (response?.userId && this.isBrowser) {
          window.localStorage.setItem('userId', response.userId);
          this.userId = window.localStorage.getItem('userId');
          this.getAllCartItem(); // Ensure cart is fetched after user creation
        }
      },
      error: (err) => {
        console.error('Error creating user:', err);
      },
    });
  }

  getAllCartItem() {
    if (!this.userId) return;

    this.http
      .get(`${this.apiUrl}/getproductsfromcartitem/${this.userId}`)
      .subscribe({
        next: (items: any) => {
          this.cartItems.next(items?.productVariants);
        },
        error: (err) => console.error('Error fetching cart items:', err),
      });
  }

  addCartItem(id: string): Observable<any> {
    return this.http
      .post(`${this.apiUrl}/addproducttocartitem`, {
        productVariants: [id],
        userId: this.userId,
      })
      .pipe(tap(() => this.getAllCartItem()));
  }

  deleteCartItem(id: string): Observable<any> {
    return this.http
      .post(`${this.apiUrl}/removeproduct`, {
        productVariants: [id],
        userId: this.userId,
      })
      .pipe(tap(() => this.getAllCartItem()));
  }
}
