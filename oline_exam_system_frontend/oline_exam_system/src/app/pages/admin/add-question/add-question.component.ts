import { Component, Inject, OnInit } from '@angular/core';
import { MatDialogRef, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { Subscriber } from 'rxjs';
import { QuestionService } from 'src/app/services/question.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-question',
  templateUrl: './add-question.component.html',
  styleUrls: ['./add-question.component.css']
})
export class AddQuestionComponent implements OnInit{

  quizData:any='';
  quizName:any='';
  selectedAnswer:any='';

  question:any={
    queContent:'',
    questionMarks:'',
    quiz:null,
    answer:[]
  };
  answer1:any={
    ansContent:'',
    isCorrect: false,
    question:null,
  };
  answer2:any={
    ansContent:'',
    isCorrect: false,
    question:null
  };
  answer3:any={
    ansContent:'',
    isCorrect: false,
    question:null
  };
  answer4:any={
    ansContent:'',
    isCorrect: false,
    question:null
  };

  constructor(public dialogRef: MatDialogRef<AddQuestionComponent>,@Inject(MAT_DIALOG_DATA) public data: any,private route:ActivatedRoute,
  private queService:QuestionService,private router:Router, private snack:MatSnackBar){}

  ngOnInit(): void{
    this.receiveQuizes();
  }

  receiveQuizes(){
    this.quizData=this.data.id;
    console.log(this.quizData);
  }

  changeAnswer(event:any){
    console.log(event.value);
    if(event.value == "1"){
      this.answer1.isCorrect = true;
      this.answer2.isCorrect = false;
      this.answer3.isCorrect = false;
      this.answer4.isCorrect = false;
    }
    else if(event.value == "2"){
      this.answer2.isCorrect = true;
      this.answer1.isCorrect = false;
      this.answer3.isCorrect = false;
      this.answer4.isCorrect = false;
    }
    else if(event.value == "3"){
      this.answer3.isCorrect = true;
      this.answer1.isCorrect = false;
      this.answer2.isCorrect = false;
      this.answer4.isCorrect = false;
    }
    else if(event.value == "4"){
      this.answer4.isCorrect = true;
      this.answer1.isCorrect = false;
      this.answer2.isCorrect = false;
      this.answer3.isCorrect = false;
    }

  }

  formSubmit(){
    this.question.quiz=this.quizData;
    this.question.answer.push(this.answer1);
    this.question.answer.push(this.answer2);
    this.question.answer.push(this.answer3);
    this.question.answer.push(this.answer4);
    console.log(this.question);
    console.log(this.selectedAnswer);
    
    // if(this.question.queContent.trim()=='' || this.question.queContent==null){
    //   this.snack.open("question content Required !! ",'',{
    //     duration:3000
    //   });
    //   return;
    // }

    
    
    this.queService.addQuestion(this.question).subscribe((data:any)=>{
      console.log(data);
      Swal.fire('Success !!','Question added successfuly','success');
      this.dialogRef.close(true);
      // this.router.navigate(['admin/department/year/subject/quiz/'+this.quizData.quizId]);
    });

    

  }


}
