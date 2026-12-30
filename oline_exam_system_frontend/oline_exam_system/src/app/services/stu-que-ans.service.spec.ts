import { TestBed } from '@angular/core/testing';

import { StuQueAnsService } from './stu-que-ans.service';

describe('StuQueAnsService', () => {
  let service: StuQueAnsService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(StuQueAnsService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
