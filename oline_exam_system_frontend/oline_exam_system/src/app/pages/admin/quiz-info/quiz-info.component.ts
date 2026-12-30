import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';

@Component({
  selector: 'app-quiz-info',
  templateUrl: './quiz-info.component.html',
  styleUrls: ['./quiz-info.component.css']
})
export class QuizInfoComponent {

  quizData:any={};
  constructor(public dialogRef: MatDialogRef<QuizInfoComponent>,@Inject(MAT_DIALOG_DATA) public data: any){}
  ngOnInit(){
    this.receiveQuizes();
  }
  receiveQuizes(){
    this.quizData=this.data.id;
    console.log(this.quizData);
    // console.log(this.quizData.subject.department.departmentName)
  }

}
