import { Component } from '@angular/core';

@Component({
  selector: 'app-hero',
  templateUrl: './hero.component.html',
  styleUrls: ['./hero.component.css'],
})
export class HeroComponent {
  images = [
    {
      src: 'https://images.pexels.com/photos/3769747/pexels-photo-3769747.jpeg?auto=compress&cs=tinysrgb&w=1200',
      title: 'Exclusive Online Offers',
      description: 'Get the best discounts on electronics and fashion!',
    },
    {
      src: 'https://images.pexels.com/photos/3944405/pexels-photo-3944405.jpeg?auto=compress&cs=tinysrgb&w=1200',
      title: 'Shop Anytime, Anywhere',
      description:
        'Enjoy seamless online shopping from the comfort of your home.',
    },
    {
      src: 'https://images.pexels.com/photos/4482900/pexels-photo-4482900.jpeg?auto=compress&cs=tinysrgb&w=1200',
      title: 'Discover Top Products',
      description: 'Explore a variety of high-quality products in our store.',
    },
  ];
}
