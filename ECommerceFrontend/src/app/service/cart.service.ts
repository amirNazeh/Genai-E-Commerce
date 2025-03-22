import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { environment } from 'src/environments/enironment';

@Injectable({
  providedIn: 'root',
})
export class CartService {
  private apiUrl = environment.apiUrl;
  userId = window.localStorage.getItem('userId');

  private cartItems = new BehaviorSubject<any>([]);
  cartCount$ = this.cartItems.asObservable();

  constructor(private http: HttpClient) {
    !this.userId && this.creatUser();
    this.getAllCartItem();
  }

  creatUser() {
    return this.http.post(`${this.apiUrl}/createUser`, {}).subscribe({
      next: (response: any) => {
        if (response?.userId) {
          window.localStorage.setItem('userId', response.userId);
          this.userId = window.localStorage.getItem('userId');
          console.log(this.userId);
        }
      },
      error: (err) => {
        console.error('Error creating user:', err);
      },
    });
  }
  getAllCartItem() {
    this.http
      .get(`${this.apiUrl}/getproductsfromcartitem/${this.userId}`)
      .subscribe({
        next: (items: any) => {
          this.cartItems.next(items.productVariants);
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
