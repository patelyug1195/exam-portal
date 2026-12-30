import { LocationStrategy } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { StuQueAnsService } from 'src/app/services/stu-que-ans.service';

@Component({
  selector: 'app-result',
  templateUrl: './result.component.html',
  styleUrls: ['./result.component.css']
})
export class ResultComponent implements OnInit{

  user:any={};
  quizId:any='';
  result:any={};
  examName:any='';
  correctAnswer:any='';
  queAttempted:any='';
  totalQue:any='';
  obtainMarks:any='';
  resultStatus:any='';

  // ===== Retry state, jab tak backend submission process nahi ho jaata =====
  isProcessing = true;
  retryCount = 0;
  maxRetries = 10;
  retryDelayMs = 2000;
  loadFailed = false;

  constructor(private route:ActivatedRoute,private stuQueAnsService:StuQueAnsService,private locationSt:LocationStrategy){}

  ngOnInit():void{
    this.quizId=this.route.snapshot.params['quizId']
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    this.getResult();
    this.preventBackButton();
  }

  preventBackButton(){
    history.pushState(null,"",location.href);
    this.locationSt.onPopState(()=>{
      history.pushState(null,"",location.href);
    });
  }

  getResult(){
    this.stuQueAnsService.getResultByStudentIdAndQuizId(this.user.studentId,this.quizId).subscribe(
      (data:any)=>{
        console.log(data);

        // Agar result abhi tak backend mein process nahi hua (data null/empty ya quiz missing hai)
        if (!data || !data.quiz) {
          this.retryIfPossible();
          return;
        }

        this.result = data;
        this.examName = data.quiz.quizName;
        this.correctAnswer = data.noOfAnswerCorrect;
        this.queAttempted = data.noOfQuestionAttempt;
        this.totalQue = data.quiz.noOfQue;
        this.obtainMarks = data.obtainMarks;
        this.resultStatus = data.resultStatus;
        this.isProcessing = false;
        this.loadFailed = false;
      },
      (error)=>{
        console.log(error);
        this.retryIfPossible();
      }
    )
  }

  private retryIfPossible(){
    if (this.retryCount < this.maxRetries) {
      this.retryCount++;
      setTimeout(()=>{
        this.getResult();
      }, this.retryDelayMs);
    } else {
      // Bahut retries ho gaye, ab give up karke error state dikhao
      this.isProcessing = false;
      this.loadFailed = true;
    }
  }

  tryAgain(){
    this.retryCount = 0;
    this.isProcessing = true;
    this.loadFailed = false;
    this.getResult();
  }
}