import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';

@Component({
  selector: 'app-tabs',
  templateUrl: './tabs.component.html',
  styleUrls: ['./tabs.component.css'],
})
export class TabsComponent {
  selectedTab: string = 'our-products';
  data = [
    {
      fileName: 'our-products',
      lable: 'Interactive Flat Panel ',
      icon: 'bi bi-tv',
    },
    {
      fileName: 'commercial',
      lable: 'Commercial Display',
      icon: 'bi bi-file-earmark-easel',
    },
  ];
  selectTab(tabName: string) {
    this.selectedTab = tabName;
  }
}
