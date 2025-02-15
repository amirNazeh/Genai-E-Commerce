import { Component } from '@angular/core';
import { CategoryService } from 'src/app/service/category.service';
import { ImageService } from 'src/app/service/image.service';
import { ProductService } from 'src/app/service/product.service';
import { TagService } from 'src/app/service/tag.service';
import { deleteDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-product-table',
  templateUrl: './product-table.component.html',
  styleUrls: ['./product-table.component.css'],
})
export class ProductTableComponent {
  AllProduct: any[] = [];
  filteredProducts: any[] = [];
  categoryList: any[] = [];
  tagList: any[] = [];

  selectedCategory: any[] = [];
  selectedTags: any[] = [];
  searchedName: string = '';

  constructor(
    private categoryService: CategoryService,
    private tagService: TagService,
    private productService: ProductService,
    private imageService:ImageService
  ) {
    this.getCategory();
    this.getTag();
    this.getProduct();
  }

  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl)
  }
  
  getCategory() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        this.categoryList = response;
      },
      error: (err: any) => {
        console.log(err);
      },
    });
  }
  getTag() {
    this.tagService.getTags().subscribe({
      next: (response: any) => {
        this.tagList = response;
      },
      error: (err: any) => {
        console.log(err);
      },
    });
  }
  getProduct() {
    this.productService.getAllProduct().subscribe({
      next: (response: any) => {
        console.log(response);
        this.AllProduct = response;
        this.filteredProducts = response;
      },
      error: (error) => {
        console.log(error);
      },
    });
  }

  onFilterChange() {
    if (
      this.selectedCategory.length === 0 &&
      this.selectedTags.length === 0 &&
      this.searchedName.length === 0
    ) {
      this.filteredProducts = this.AllProduct;
    } else {
      this.filteredProducts = this.AllProduct.filter((product) => {
        const matchesCategory =
          this.selectedCategory.length === 0 ||
          product.categories.some((category: any) =>
            this.selectedCategory.some(
              (selectedCategory) => selectedCategory.name === category.name
            )
          );

        const matchesTag =
          this.selectedTags.length === 0 ||
          product.tags.some((tag: any) =>
            this.selectedTags.some(
              (selectedTag) => selectedTag.name === tag.name
            )
          );

        const matchesName =
          this.searchedName.length === 0 ||
          product.name.toLowerCase().includes(this.searchedName.toLowerCase());
        return matchesCategory && matchesTag && matchesName;
      });
    }
  }

  deleteProduct(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.productService.deleteProduct(id).subscribe({
          next: () => {
            this.getProduct();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }
}
