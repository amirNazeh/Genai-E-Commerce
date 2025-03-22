import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root',
})
export class ProductService {
  private apiUrl = environment.apiUrl;
  private userId = window.localStorage.getItem('userId');
  constructor(private http: HttpClient) {}

  getAllProduct(): Observable<any> {
    return this.http.get(`${this.apiUrl}/getallproducts`);
  }
  getProductById(id: any): Observable<any> {
    return this.http.get(`${this.apiUrl}/getproduct/${id}`);
  }
  addProduct(formData: FormData): Observable<any> {
    return this.http.post(`${this.apiUrl}/addproduct2`, formData);
  }

  updateProduct(formData: FormData): Observable<any> {
    return this.http.post(`${this.apiUrl}/updateproduct`, formData);
  }

  deleteProduct(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/delete/product`, { productId: id });
  }
}
