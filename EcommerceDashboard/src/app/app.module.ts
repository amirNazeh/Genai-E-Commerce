import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ProductFormComponent } from './pages/product-form/product-form.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { DialogModule } from 'primeng/dialog';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { IntercptorService } from './service/intercptor.service';
import { ProductTableComponent } from './pages/product-table/product-table.component';
import { TableModule } from 'primeng/table';
import { MenuModule } from 'primeng/menu';
import { FileUploadModule } from 'primeng/fileupload';
import { MultiSelectModule } from 'primeng/multiselect';
import { DropdownModule } from 'primeng/dropdown';
import { SelectButtonModule } from 'primeng/selectbutton';
import { SidebarComponent } from './component/sidebar/sidebar.component';
import { SidebarModule } from 'primeng/sidebar';
import { ShippingComponent } from './pages/shipping/shipping.component';
import { ShippingFormComponent } from './pages/shipping/shipping-form/shipping-form.component';
import { CategoryComponent } from './pages/category/category.component';
import { TagsComponent } from './pages/tags/tags.component';
import { UsersComponent } from './pages/users/users.component';

@NgModule({
  declarations: [
    AppComponent,
    ProductFormComponent,
    ProductTableComponent,
    SidebarComponent,
    ShippingComponent,
    ShippingFormComponent,
    CategoryComponent,
    TagsComponent,
    UsersComponent,
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    ReactiveFormsModule,

    FormsModule,
    TableModule,
    MenuModule,
    HttpClientModule,
    CommonModule,
    DialogModule,
    BrowserAnimationsModule,
    SweetAlert2Module.forRoot(),
    FileUploadModule,
    MultiSelectModule,
    DropdownModule,
    SelectButtonModule,
    SidebarModule,
  ],
  providers: [
    { provide: HTTP_INTERCEPTORS, useClass: IntercptorService, multi: true },
  ],
  bootstrap: [AppComponent],
})
export class AppModule {}
