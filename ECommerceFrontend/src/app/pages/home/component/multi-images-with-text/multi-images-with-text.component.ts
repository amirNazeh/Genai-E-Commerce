import { Component, Input } from '@angular/core';

@Component({
  selector: 'app-multi-images-with-text',
  templateUrl: './multi-images-with-text.component.html',
  styleUrls: ['./multi-images-with-text.component.css'],
})
export class MultiImagesWithTextComponent {
  data = {
    title: 'Shop Now',
    service: [
      {
        id: 1,
        title: 'Lorem ipsum dolor ',

        summary:
          'Lorem ipsum dolor sit amet, consectetur adipisicing elit. Voluptatum, ex',

        image: './assets/shop1.png',
      },
      {
        id: 1,
        title: 'Lorem ipsum dolor ',

        summary:
          'Lorem ipsum dolor sit amet, consectetur adipisicing elit. Voluptatum, ex',

        image: './assets/shop2.png',
      },
      {
        id: 1,
        title: 'Lorem ipsum dolor ',

        summary:
          'Lorem ipsum dolor sit amet, consectetur adipisicing elit. Voluptatum, ex',

        image: './assets/shop3.png',
      },
      {
        id: 1,
        title: 'Lorem ipsum dolor ',

        summary:
          'Lorem ipsum dolor sit amet, consectetur adipisicing elit. Voluptatum, ex',

        image: './assets/shop4.png',
      },
    ],
  };
}
