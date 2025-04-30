import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HeroCaruselComponent } from './hero-carusel.component';

describe('HeroCaruselComponent', () => {
  let component: HeroCaruselComponent;
  let fixture: ComponentFixture<HeroCaruselComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [HeroCaruselComponent]
    });
    fixture = TestBed.createComponent(HeroCaruselComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
