import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root',
})
export class ShippingService {
  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}

  getAllShippings(): Observable<any> {
    return this.http.get(`${this.apiUrl}/getshipping`);
  }
  getShippingByID(id: any): Observable<any> {
    return this.http.get(`${this.apiUrl}/getshipping/${id}`);
  }
  addShipping(data: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/addshipping`, data);
  }
  updateShipping(data: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/updateshipping`, data);
  }
  deleteShipping(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/deleteshipping`, { shippingId: id });
  }
}
