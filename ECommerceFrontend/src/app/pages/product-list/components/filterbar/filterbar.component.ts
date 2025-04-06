import { Component } from '@angular/core';
import { CategoryService } from 'src/app/service/category.service';
import { TagService } from 'src/app/service/tag.service';

@Component({
  selector: 'app-filterbar',
  templateUrl: './filterbar.component.html',
  styleUrls: ['./filterbar.component.css'],
})
export class FilterbarComponent {
  categoryList: any = [];
  tagList: any = [];

  constructor(
    private categoryService: CategoryService,
    private tagService: TagService
  ) {
    this.getCategories();
    this.getTags();
  }

  getCategories() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        this.categoryList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
  getTags() {
    this.tagService.getTags().subscribe({
      next: (response) => {
        this.tagList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
}
