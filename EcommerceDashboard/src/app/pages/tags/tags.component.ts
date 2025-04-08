import { Component } from '@angular/core';
import { TagService } from 'src/app/service/tag.service';
import { deleteDialog, saveChangeDialog } from 'src/app/shared/dialog';

@Component({
  selector: 'app-tags',
  templateUrl: './tags.component.html',
  styleUrls: ['./tags.component.css'],
})
export class TagsComponent {
  tagList: any[] = [];
  tagDialog: boolean = false;
  selectedTagItem: any;
  constructor(private tagService: TagService) {
    this.getTag();
  }
  getTag() {
    this.tagService.getTags().subscribe({
      next: (response) => {
        console.log(response);
        this.tagList = response;
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  addTag(data: any) {
    console.log(data.value);
    this.tagService.addTags(data.value).subscribe({
      next: (res) => {
        console.log(res);
        this.tagDialog = false;
        data.reset();

        this.getTag();
      },
      error: (error) => {
        console.log(error);
        this.tagDialog = false;
      },
    });
  }

  deleteTag(id: any) {
    deleteDialog().then((result) => {
      if (result.isConfirmed) {
        this.tagService.deleteTags(id).subscribe({
          next: (res) => {
            console.log(res);
            this.getTag();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
    });
  }
  updateTag() {
    this.tagDialog = false;
    saveChangeDialog().then((result) => {
      if (result.isConfirmed) {
      }
      this.selectedTagItem = null;
    });
  }
  openEditDialog(tag: any) {
    this.tagDialog = true;
    this.selectedTagItem = tag;
  }

  submit(form: any) {
    if (this.selectedTagItem) {
      this.updateTag();
    } else this.addTag(form);
  }
}
