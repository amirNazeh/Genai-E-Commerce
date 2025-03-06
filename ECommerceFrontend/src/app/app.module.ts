import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ProductDetailsComponent } from './pages/product-details/product-details.component';
import { AccordionModule } from 'primeng/accordion';
import { GalleriaModule } from 'primeng/galleria';
import { RatingModule } from 'primeng/rating';
import { CarouselModule } from 'primeng/carousel';
import {
  HTTP_INTERCEPTORS,
  HttpClient,
  HttpClientModule,
} from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ProductListComponent } from './pages/product-list/product-list.component';
import { IntercptorService } from './service/intercptor.service';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { CartComponent } from './pages/cart/cart.component';
import { HeadrComponent } from './component/headr/headr.component';
import { FooterComponent } from './component/footer/footer.component';
import { HeroComponent } from './pages/product-list/component/hero/hero.component';
import { BadgeModule } from 'primeng/badge';
import { DialogModule } from 'primeng/dialog';
import { QuickViewComponent } from './pages/product-list/component/quick-view/quick-view.component';

@NgModule({
  declarations: [
    AppComponent,
    ProductDetailsComponent,
    ProductListComponent,
    CartComponent,
    HeadrComponent,
    FooterComponent,
    HeroComponent,
    QuickViewComponent,
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    CommonModule,
    BadgeModule,
    CarouselModule,
    AccordionModule,
    HttpClientModule,
    RatingModule,
    FormsModule,
    GalleriaModule,
    BrowserAnimationsModule,
    SweetAlert2Module.forRoot(),
    DialogModule,
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: IntercptorService, multi: true },
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
