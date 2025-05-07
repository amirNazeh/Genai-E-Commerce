import { Injectable, Inject, PLATFORM_ID } from '@angular/core';
import {
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpErrorResponse,
  HttpResponse,
  HttpInterceptor,
} from '@angular/common/http';
import { Observable, catchError, throwError, finalize, tap } from 'rxjs';
import { SafeAlertService } from './safe-alert/safe-alert.service';
import { isPlatformServer } from '@angular/common';

@Injectable({
  providedIn: 'root',
})
export class IntercptorService implements HttpInterceptor {
  constructor(
    private alertService: SafeAlertService,
    @Inject(PLATFORM_ID) private platformId: Object
  ) {}

  intercept(
    request: HttpRequest<any>,
    next: HttpHandler
  ): Observable<HttpEvent<any>> {
    const isSSR = isPlatformServer(this.platformId);

    if (isSSR) {
      console.log('[SSR HTTP Request]', request.method, request.url);
    }

    this.alertService.showLoading({
      background: 'transparent',
      backdrop: 'rgba(0, 0, 0, 0.5)',
      showConfirmButton: false,
      allowOutsideClick: false,
    });

    return next.handle(request).pipe(
      catchError((error: HttpErrorResponse) => {
        if (isSSR) {
          console.error('[SSR HTTP Error]', request.url, error.message);
        }

        this.alertService.show({
          icon: 'error',
          title: 'Error',
          text: error?.error?.message ?? error?.message ?? 'Something went wrong!',
        });

        return throwError(() => error);
      }),
      tap((event) => {
        if (event instanceof HttpResponse && request.method === 'POST') {
          const responseMessage = event.body?.ok || 'Operation successful!';
          setTimeout(() => {
            this.alertService.show({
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
        this.alertService.closeIfLoading();
      })
    );
  }
}
