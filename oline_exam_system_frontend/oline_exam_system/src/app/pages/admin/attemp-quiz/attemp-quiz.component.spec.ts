import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AttempQuizComponent } from './attemp-quiz.component';

describe('AttempQuizComponent', () => {
  let component: AttempQuizComponent;
  let fixture: ComponentFixture<AttempQuizComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AttempQuizComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AttempQuizComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
