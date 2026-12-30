import { Component, Inject, OnInit } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { ActivatedRoute, Route } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';

@Component({
  selector: 'app-user-quiz',
  templateUrl: './user-quiz.component.html',
  styleUrls: ['./user-quiz.component.css']
})
export class UserQuizComponent{

  quizData:any='';
  constructor(public dialogRef: MatDialogRef<UserQuizComponent>,@Inject(MAT_DIALOG_DATA) public data: any){}

  ngOnInit():void{
    this.receiveQuizes();
}

receiveQuizes(){
  this.quizData=this.data.id;
  console.log(this.quizData);
}

}
