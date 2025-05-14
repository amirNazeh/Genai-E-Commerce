import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ProductDetailsComponent } from './pages/product-details/product-details.component';
import { AccordionModule } from 'primeng/accordion';
import { GalleriaModule } from 'primeng/galleria';
import { RatingModule } from 'primeng/rating';
import { CarouselModule } from 'primeng/carousel';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ProductListComponent } from './pages/product-list/product-list.component';
import { IntercptorService } from './service/intercptor.service';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { CartComponent } from './pages/cart/cart.component';
import { HeadrComponent } from './component/headr/headr.component';
import { FooterComponent } from './component/footer/footer.component';
import { BadgeModule } from 'primeng/badge';
import { DialogModule } from 'primeng/dialog';
import { HomeComponent } from './pages/home/home.component';
import { BannerComponent } from './pages/home/component/banner/banner.component';
import { CaruselProductsComponent } from './pages/home/component/carusel-products/carusel-products.component';
import { CategoriesComponent } from './pages/home/component/categories/categories.component';
import { HeroComponent } from './pages/home/component/hero/hero.component';
import { MultiImagesWithTextComponent } from './pages/home/component/multi-images-with-text/multi-images-with-text.component';
import { ProductCardComponent } from './pages/home/component/product-card/product-card.component';
import { QuickViewComponent } from './pages/home/component/quick-view/quick-view.component';
import { TabsComponent } from './pages/home/component/tabs/tabs.component';
import { FilterbarComponent } from './pages/product-list/components/filterbar/filterbar.component';
import { CheckboxModule } from 'primeng/checkbox';
import { SliderModule } from 'primeng/slider';
import { MenubarModule } from 'primeng/menubar';
import { MegaMenuModule } from 'primeng/megamenu';
import {
  NgxGoogleAnalyticsModule,
  NgxGoogleAnalyticsRouterModule,
} from 'ngx-google-analytics';

import { WishListComponent } from './pages/wish-list/wish-list.component';
import { ContactComponent } from './pages/contact/contact.component';
import { FaqComponent } from './pages/faq/faq.component';
import { ReviewsComponent } from './pages/product-details/component/reviews/reviews.component';
import { UserDataComponent } from './pages/profile/components/user-data/user-data.component';
import { ProfileComponent } from './pages/profile/profile.component';
import { ProfileDetailsComponent } from './pages/profile/components/profile-details/profile-details.component';
import { OrderHistoryComponent } from './pages/profile/components/order-history/order-history.component';
import { TagModule } from 'primeng/tag';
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
    CategoriesComponent,
    ProductCardComponent,
    BannerComponent,
    CaruselProductsComponent,
    MultiImagesWithTextComponent,
    TabsComponent,
    HomeComponent,
    FilterbarComponent,
    WishListComponent,
    ContactComponent,
    FaqComponent,
    ReviewsComponent,
    ProfileComponent,
    UserDataComponent,
    ProfileDetailsComponent,
    OrderHistoryComponent,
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
    ReactiveFormsModule,
    GalleriaModule,
    BrowserAnimationsModule,
    SweetAlert2Module.forRoot(),
    DialogModule,
    CheckboxModule,
    SliderModule,
    MenubarModule,
    MegaMenuModule,
    TagModule,
    NgxGoogleAnalyticsModule.forRoot('G-4QHYZ5P882'),
    NgxGoogleAnalyticsRouterModule.forRoot(),
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: IntercptorService, multi: true },
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
