import { Component } from '@angular/core';
import { NgForm } from '@angular/forms';
import { CategoryService } from 'src/app/service/category.service';
import { ImageService } from 'src/app/service/image.service';
import { deleteDialog, saveChangeDialog } from 'src/app/shared/dialog';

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
  selectedCategoryItem: any = { name: '', imageUrl: '' };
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

  updateCategory() {
    const formData = new FormData();
    console.log(this.selectedCategoryItem.name);
    formData.append('name', this.selectedCategoryItem.name);

    if (this.selectedFile) {
      formData.append('image', this.selectedFile);
    }

    this.dialog.categoryDialog = false;
    saveChangeDialog().then((result) => {
      if (result.isConfirmed) {
        this.categoryService
          .updateCategory(formData, this.selectedCategoryItem.categoryId)
          .subscribe({
            next: () => {
              this.dialog.categoryDialog = false;

              this.selectedFile = '';
              this.selectedImage = '';
              this.getCategory();
            },
            error: () => {},
          });
      }
    });
    this.resetDialog();
  }
  openEditDialog(category: any) {
    console.log(category);
    this.dialog.categoryDialog = true;
    this.selectedCategoryItem = { ...category };
  }
  resetDialog() {
    this.dialog.categoryDialog = false;
    this.selectedCategoryItem = { name: '', imageUrl: '' };
  }
  submit(form: any) {
    if (this.selectedCategoryItem?.categoryId) {
      this.updateCategory();
    } else this.addCategory(form);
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
