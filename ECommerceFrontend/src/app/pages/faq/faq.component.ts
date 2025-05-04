import { Component } from '@angular/core';

@Component({
  selector: 'app-faq',
  templateUrl: './faq.component.html',
  styleUrls: ['./faq.component.css'],
})
export class FaqComponent {
  faq = [
    {
      ask: 'Can I cancel my order?',
      answer:
        'You can cancel before it ships. Contact customer service via WhatsApp or email as soon as possible.',
    },
    {
      ask: 'What Is (Name) and How its Sell?',
      answer: 'Lorem ipsum dolor sit amet...',
    },
    {
      ask: 'Can I Get a Fashion Designer here? ',
      answer: 'Lorem ipsum dolor sit amet...',
    },
    {
      ask: 'Can I return or exchange an item?',
      answer: 'Lorem ipsum dolor sit amet...',
    },
    {
      ask: 'How do I know my size?',
      answer: 'Lorem ipsum dolor sit amet...',
    },
    {
      ask: 'How long does delivery take?',
      answer: 'Lorem ipsum dolor sit amet...',
    },
  ];
}
