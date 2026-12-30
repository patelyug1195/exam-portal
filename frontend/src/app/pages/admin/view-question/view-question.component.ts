import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute, Router } from '@angular/router';
import { QuestionService } from 'src/app/services/question.service';
import { QuizService } from 'src/app/services/quiz.service';
import Swal from 'sweetalert2';
import { AddQuestionComponent } from '../add-question/add-question.component';
import { UpdateQuestionComponent } from '../update-question/update-question.component';


@Component({
  selector: 'app-view-question',
  templateUrl: './view-question.component.html',
  styleUrls: ['./view-question.component.css']
})
export class ViewQuestionComponent implements OnInit{

  quizId:any='';
  quizName:any='';
  quiz:any=[];
  questions:any=[];
  disable: boolean = false;


  constructor(private route:ActivatedRoute,private queDialog:MatDialog, private quizService:QuizService,
    private queService:QuestionService,private router: Router){}

  ngOnInit(): void{
    this.quizId = this.route.snapshot.params['quizId']
    // console.log(this.quizId);
    this.getQuizById();
    this.getQuestionByQuizId();
  }

  
  getQuizById(){
    this.quizService.getQuizById(this.route.snapshot.params['quizId']).subscribe((data:any)=>{
      this.quiz=data;
      this.quizName = data.quizName;
      console.log(data);
    });
  }

  getQuestionByQuizId(){
    this.queService.getByQuizId(this.route.snapshot.params['quizId']).subscribe((data:any)=>{
        console.log(data);
        this.questions=data;
    });
  }

  deleteQuestion(questionId:number){
    // console.log(questionId);
    // this.queService.deleteQuestion(questionId).subscribe((data:any)=>{
    //     console.log(data);
    // });
    Swal.fire({
        title: 'Are You Sure?',
        text: 'You will  not be able to recover deleted record! ',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'No,Keep it'
      }).then((result)=>{
        if(result.value){
            console.log(questionId);
            this.queService.deleteQuestion(questionId).subscribe((data:any)=>{
                console.log(data);
                this.getQuestionByQuizId();
            });
        }
      });
  }

  addQuestion(quizData:any){
    console.log(quizData);
    const dialogClose =this.queDialog.open(AddQuestionComponent,{
      data: {
        id:quizData
      },
      height:'600px',
      width:'800px',
    });

    dialogClose.afterClosed().subscribe((result:any) => {
      
      if(result){
        this.getQuestionByQuizId();
      }
        // this.router.navigate(['.'], { relativeTo: this.route });
      }); 
  }


  updateQuestion(question:any){
    console.log(question);
    const dialogRef = this.queDialog.open(UpdateQuestionComponent,{
      data: {
        queData:question
      },
      height:'600px',
      width:'800px',
    });

    dialogRef.afterClosed().subscribe((result:any) => {
      if(result){
        this.getQuestionByQuizId();
      }
        
        // this.router.navigate(['.'], { relativeTo: this.route });
      });
  }

  addDisable(){
    if(this.questions.length >= this.quiz.noOfQue){
      return true;
    }
    else{
      return false;
    }
  }

}
