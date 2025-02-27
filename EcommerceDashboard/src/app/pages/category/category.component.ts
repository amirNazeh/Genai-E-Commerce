import { Component } from '@angular/core';
import { NgForm } from '@angular/forms';
import { CategoryService } from 'src/app/service/category.service';
import { ImageService } from 'src/app/service/image.service';
import { deleteDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-category',
  templateUrl: './category.component.html',
  styleUrls: ['./category.component.css'],
})
export class CategoryComponent {
  dialog = {
    categoryDialog: false,
  };
  selectedFile!: '';
  selectedImage: string = '';
  categoryList: any = [];
  constructor(
    private categoryService: CategoryService,
    private imageService: ImageService
  ) {
    this.getCategory();
  }
  getFullImageUrl(relativeUrl: string): string {
    return this.imageService.getImagePath(relativeUrl);
  }
  handleImage(e: any) {
    console.log(e);
    this.selectedFile = e.target.files[0];
    this.selectedImage = URL.createObjectURL(e.target.files[0]);
  }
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
  addCategory(form: NgForm) {
    const formData = new FormData();
    formData.append('name', form.value.name);
    if (this.selectedFile) {
      formData.append('image', this.selectedFile);
    }

    this.categoryService.addCategoryWithImage(formData).subscribe({
      next: () => {
        this.dialog.categoryDialog = false;
        form.reset();
        this.selectedFile = '';
        this.selectedImage = '';
        this.getCategory();
      },
      error: () => {
        this.dialog.categoryDialog = false;
      },
    });
  }

  deleteCategory(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.categoryService.deleteCategories(id).subscribe({
          next: () => {
            this.getCategory();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }
}
