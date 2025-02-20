import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environment/enironment';

@Injectable({
  providedIn: 'root',
})
export class ReviewService {
  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}
  addAndUpdateReview(formData: FormData): Observable<any> {
    return this.http.post(`${this.apiUrl}/addreview`, formData);
  }
}
