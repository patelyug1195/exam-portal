import { TestBed } from '@angular/core/testing';

import { GrafanaServiceService } from './grafana-service.service';

describe('GrafanaServiceService', () => {
  let service: GrafanaServiceService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(GrafanaServiceService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
