import { TestBed } from '@angular/core/testing';

import { SafeAlertService } from './safe-alert.service';

describe('SafeAlertService', () => {
  let service: SafeAlertService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(SafeAlertService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
