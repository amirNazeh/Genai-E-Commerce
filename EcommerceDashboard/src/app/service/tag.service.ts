import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root',
})
export class TagService {
  private apiUrl = environment.apiUrl;
  constructor(private http: HttpClient) {}

  getTags(): Observable<any> {
    return this.http.get(`${this.apiUrl}/gettags`);
  }
  addTags(data: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/addtag`, data);
  }
  updateTag(data: any): Observable<any> {
    return this.http.patch(`${this.apiUrl}/editTag/${data?.tagId}`, {name:data?.name});
  }
  deleteTags(id: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/delete/tag`, { tagId: id });
  }
}
