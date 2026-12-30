import { Component, OnInit, ViewChild } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';
import { QuizInfoComponent } from '../quiz-info/quiz-info.component';
import { MatDialog } from '@angular/material/dialog';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-view-quiz',
  templateUrl: './view-quiz.component.html',
  styleUrls: ['./view-quiz.component.css']
})
export class ViewQuizComponent implements OnInit{

  quizes:any=[];
  subjectName:any='';
  departmentName:any='';
  yearName:any='';
  yearId:number=0;
  year:any='';
  currentTime:any='';
  displayedColumns:string[]=['quizname','subject','starttime','endtime','year','question','action','attempt']
  
  dataSource!: MatTableDataSource<any>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private route:ActivatedRoute, private quizService:QuizService, 
    private router:Router, private yearService:YearService,private subService:SubjectService,
    private dialog:MatDialog,private datepipe: DatePipe){}

  ngOnInit():void{
    console.log(this.route.snapshot.params['subjectId']);
    this.getQuizBySubjectId();
    this.getSubjectById();
    this.currentTime = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss');
  }

  getQuizBySubjectId(){
    this.quizService.getQuizBySubjectId(this.route.snapshot.params['subjectId']).subscribe((data:any)=>{
      console.log(data);
      this.quizes = data;
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    });
  }

  getSubjectById(){
    this.subService.getSubjectById(this.route.snapshot.params['subjectId']).subscribe((data:any)=>{
      this.subjectName = data.subjectName;
      this.departmentName = data.department.departmentName;
      this.yearId = data.yearId;
      console.log(this.yearId);
      this.getYear();
      // console.log(data);
    })
  }
  getYear(){
    this.yearService.getyear(this.yearId).subscribe((data:any)=>{
      this.yearName = data.year;
    });
  }

  deleteQuiz(quiz:any){
    if(quiz.startTime < this.currentTime){
      Swal.fire('Warning', 'You can\'t delete the quiz because the start time of the quiz has ended.','warning');
    }else{
      Swal.fire({
        title: 'Are You Sure?',
        text: 'You will  not be able to recover deleted record! ',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'No,Keep it'
      }).then((result)=>{
        if(result.value){
          this.quizService.deleteQuiz(quiz.quizId).subscribe((data:any)=>{
            console.log(data);
            this.getQuizBySubjectId();
          });
        }
      });
    }
    
  }

updateQuiz(quiz:any){
  console.log(quiz);
  if(quiz.startTime < this.currentTime){
    Swal.fire('Warning', 'You can\'t update the quiz because the start time of the quiz has ended.','warning');
  }else{
    this.router.navigate(['/admin/update-quiz/'+quiz.quizId]);
  }
}

getYearById(yearId:number){
  this.yearService.getyear(yearId).subscribe((data:any)=>{
   this.year = data.year;
  });
  return `${this.year}`
}

quizDetails(quiz:any){
    const dialogClose =this.dialog.open(QuizInfoComponent ,{
      data: {
        id:quiz
      },
      height:'300px',
      width:'600px',
    });
  
    dialogClose.afterClosed().subscribe((result:any) => {
      // console.log('The dialog was closed');
      this.router.navigate(['.'], { relativeTo: this.route });
      this.getQuizBySubjectId();
    });
  }
}
