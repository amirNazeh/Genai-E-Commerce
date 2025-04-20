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
  selectedTagItem: any = { name: '' };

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
        this.tagService.updateTag(this.selectedTagItem).subscribe({
          next: () => {
            this.getTag();
          },
          error: (error) => {
            console.log(error);
          },
        });
      }
      this.resetDialog();
    });
  }
  openEditDialog(tag: any) {
    this.tagDialog = true;
    this.selectedTagItem = { ...tag };
  }
  resetDialog() {
    this.tagDialog = false;
    this.selectedTagItem = { name: '' };
  }
  submit(form: any) {
    if (this.selectedTagItem?.tagId) {
      this.updateTag();
    } else this.addTag(form);
  }
}
