import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environment/enironment';

@Injectable({
  providedIn: 'root',
})
export class CartService {
  private apiUrl = environment.apiUrl;
  userId = window.localStorage.getItem('userId');

  constructor(private http: HttpClient) {
    !this.userId && this.creatUser();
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
  getAllCartItem(): Observable<any> {
    return this.http.get(
      `${this.apiUrl}/getproductsfromcartitem/${this.userId}`
    );
  }

  addCartItem(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/addproducttocartitem`, {
      productVariants: [id],
      userId: this.userId,
    });
  }

  deleteCartItem(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/removeproduct`, {
      productVariants: [id],
      userId: this.userId,
    });
  }
}
