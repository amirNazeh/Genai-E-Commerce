import { Component } from '@angular/core';
import { CarouselResponsiveOptions } from 'primeng/carousel';
import { CategoryService } from 'src/app/service/category.service';
import { ImageService } from 'src/app/service/image.service';

@Component({
  selector: 'app-categories',
  templateUrl: './categories.component.html',
  styleUrls: ['./categories.component.css'],
})
export class CategoriesComponent {
  constructor(
    private categoryService: CategoryService,
    private imageService: ImageService
  ) {
    this.getCategory();
  }
  categoryList: any = [];
  getCategory() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        this.categoryList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
  }
  responsiveOptions = [
    { breakpoint: '1200px', numVisible: 8, numScroll: 1 },
    { breakpoint: '992px', numVisible: 6, numScroll: 1 },
    { breakpoint: '768px', numVisible: 4, numScroll: 1 },
    { breakpoint: '576px', numVisible: 3, numScroll: 1 },
  ];
}
