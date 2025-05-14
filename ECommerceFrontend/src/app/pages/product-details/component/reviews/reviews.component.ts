import { Component, Input, ViewChild } from '@angular/core';
import { NgForm } from '@angular/forms';
import { ReviewService } from 'src/app/service/review.service';

@Component({
  selector: 'app-reviews',
  templateUrl: './reviews.component.html',
  styleUrls: ['./reviews.component.css'],
})
export class ReviewsComponent {
  @Input() productItem: any;
  userId = window.localStorage.getItem('userId');
  @ViewChild('reviewForm') reviewForm!: NgForm;
  constructor(private rewiew: ReviewService) {}
}
