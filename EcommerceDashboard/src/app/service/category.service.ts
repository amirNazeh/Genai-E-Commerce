import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root',
})
export class CategoryService {
  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}

  getCategories(): Observable<any> {
    return this.http.get(`${this.apiUrl}/getCategories`);
  }
  addCategories(data: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/addcategory`, data);
  }
  addCategoryWithImage(data: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/addcategory2`, data);
  }

  deleteCategories(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/delete/category`, {
      categoryId: id,
    });
  }
}
