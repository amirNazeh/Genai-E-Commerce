import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ProductFormComponent } from './pages/product-form/product-form.component';
import { ProductTableComponent } from './pages/product-table/product-table.component';
import { ShippingComponent } from './pages/shipping/shipping.component';
import { ShippingFormComponent } from './pages/shipping/shipping-form/shipping-form.component';
import { CategoryComponent } from './pages/category/category.component';
import { TagsComponent } from './pages/tags/tags.component';
import { UsersComponent } from './pages/users/users.component';

const routes: Routes = [
  { path: '', redirectTo: 'product-Table', pathMatch: 'full' },
  { path: 'product-From/:id', component: ProductFormComponent },
  { path: 'product-From', component: ProductFormComponent },

  { path: 'product-Table', component: ProductTableComponent },
  { path: 'categories', component: CategoryComponent },
  { path: 'tags', component: TagsComponent },
  { path: 'shipping', component: ShippingComponent },
  { path: 'shippingForm', component: ShippingFormComponent },
  { path: 'shippingForm/:id', component: ShippingFormComponent },
  { path: 'users', component: UsersComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
