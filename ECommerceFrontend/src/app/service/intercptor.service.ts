import {
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpErrorResponse,
  HttpResponse,
} from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, catchError, throwError, finalize, tap } from 'rxjs';
import Swal from 'sweetalert2';

@Injectable({
  providedIn: 'root',
})
export class IntercptorService {
  constructor() {}

  intercept(
    request: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {
    const clonedRequest = request.clone({
      setHeaders: {},
    });

    // عرض شاشة التحميل
    Swal.fire({
      didOpen: () => {
        Swal.showLoading();
      },
      background: 'transparent',
      backdrop: 'rgba(0, 0, 0, 0.5)',

      showConfirmButton: false,
      allowOutsideClick: false,
    });

    return next.handle(clonedRequest).pipe(
      // التعامل مع الأخطاء
      catchError((error: HttpErrorResponse) => {
        console.log(error);

        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Something went wrong!',
        });

        return throwError(() => error);
      }),

      // التعامل مع الاستجابة الناجحة
      tap((event) => {
        console.log(event);
        if (event instanceof HttpResponse && request.method === 'POST') {
          const responseMessage = event.body?.ok || 'Operation successful!';
          setTimeout(() => {
            Swal.fire({
              toast: true,
              position: 'top',
              icon: 'success',
              title: responseMessage,

              timer: 2000,
              showConfirmButton: false,
              timerProgressBar: true,
            });
          }, 100);
        }
      }),
      finalize(() => {
        if (Swal.isLoading()) {
          Swal.close();
        }
      })
    );
  }
}
