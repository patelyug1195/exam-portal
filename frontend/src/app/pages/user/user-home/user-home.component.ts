import { DatePipe } from '@angular/common';
import { Component, OnInit, OnDestroy } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import { UserQuizComponent } from '../user-quiz/user-quiz.component';

@Component({
  selector: 'app-user-home',
  templateUrl: './user-home.component.html',
  styleUrls: ['./user-home.component.css']
})
export class UserHomeComponent implements OnInit, OnDestroy {

  user:any={};
  quizes:any=[];
  department:any='';
  year:any='';
  isLoading = true;
  currentTime: string = '';
  private timerInterval: any;

  constructor(private quizService:QuizService,private viewDialog:MatDialog,private router:Router,
    private route:ActivatedRoute,private datepipe: DatePipe){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    this.department = this.user.department.departmentName;
    this.year = this.user.year.year;
    console.log(this.user);
    this.updateCurrentTime();
    this.getQuizByYearId();

    // Check periodically so expired quizzes disappear dynamically in real time
    this.timerInterval = setInterval(() => {
      this.updateCurrentTime();
    }, 5000);
  }

  ngOnDestroy(): void {
    if (this.timerInterval) {
      clearInterval(this.timerInterval);
    }
  }

  updateCurrentTime(): void {
    this.currentTime = this.datepipe.transform(new Date(), 'yyyy-MM-ddTHH:mm:ss') || '';
  }

  isQuizExpired(quiz: any): boolean {
    if (!quiz || !quiz.endTime) {
      return true;
    }
    const end = this.datepipe.transform(quiz.endTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC') || '';
    return this.currentTime > end;
  }

  getActiveQuizesCount(): number {
    if (!this.quizes || this.quizes.length === 0) {
      return 0;
    }
    return this.quizes.filter((q: any) => !this.isQuizExpired(q)).length;
  }

  getQuizByYearId(){
    this.quizService.getQuizByYearId(this.user.year.yearId).subscribe((data:any)=>{
      this.quizes = data || [];
      console.log(this.quizes);
      this.isLoading = false;
    }, (error) => {
      console.log('Error fetching quizzes:', error);
      this.isLoading = false;
    });
  }

  startQuiz(quiz:any){

    this.router.navigate(['/user/quiz/instruction/'+quiz.quizId]);

    // this.starttime = this.datepipe.transform(quiz.endTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');
    // this.currenttime = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss'); //start time

    // // Create Date objects from the converted timestamps
    // this.startTimeDate = new Date(this.starttime).getTime();
    // this.currentTimeDate = new Date(this.currenttime).getTime();

    // console.log(this.startTimeDate);
    // console.log(this.currentTimeDate);
    // if(this.currentTimeDate < this.startTimeDate){
    //   this.isDisabled = true;
    // }
    // if(this.currentTimeDate > this.startTimeDate + 900000){
    //   this.isDisabled = true;
    // }

  }

  addQuestion(quizData:any){

    console.log(quizData);

    const dialogClose =this.viewDialog.open(UserQuizComponent,{
      data: {
        id:quizData
      },
      height:'300px',
      width:'300px',
    });

    dialogClose.afterClosed().subscribe((result:any) => {
        // console.log('The dialog was closed');
        
        this.router.navigate(['.'], { relativeTo: this.route });
      });
  }
  
}
