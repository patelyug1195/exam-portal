import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import { StuQueAnsService } from 'src/app/services/stu-que-ans.service';
import { QuizInfoComponent } from '../quiz-info/quiz-info.component';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-attemp-quiz',
  templateUrl: './attemp-quiz.component.html',
  styleUrls: ['./attemp-quiz.component.css']
})
export class AttempQuizComponent implements OnInit{

  quizId:any='';
  quizData:any={};
  attemptedData:any=[];
  displayedColumns:string[]=['studentname','username','quizname','starttime','endtime','noOfQueAtemp','totalQue','correctAns','obtainMarks','totalQuizMarks','passingmarks','resultstatus']
  dataSource!: MatTableDataSource<any>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private route:ActivatedRoute,private quizService:QuizService,private stuQueAnsService:StuQueAnsService,
    private http:HttpClient){}

  ngOnInit():void{
    console.log(this.route.snapshot.params['quizId']);
    this.quizId = this.route.snapshot.params['quizId']
    this.getQuizById();
    this.getAttemptedByQuizId();
  }

  getQuizById(){
    this.quizService.getQuizById(this.route.snapshot.params['quizId']).subscribe((data:any)=>{
      console.log(data);
      this.quizData = data;
    });
  }

  getAttemptedByQuizId(){
    this.stuQueAnsService.getAttemptedByQuizId(this.route.snapshot.params['quizId']).subscribe((data:any)=>{
      console.log(data);
      this.attemptedData = data;
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;

    })
  }

  download(){
    this.stuQueAnsService.downloadCSVFile(this.route.snapshot.params['quizId']).subscribe((blob:Blob)=>{
        const url = window.URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = 'result.csv';
        document.body.appendChild(a);
        a.click();
        document.body.removeChild(a);
    })
  }
  
  // download(){
  //   this.http.get('http://localhost:8080/student_quiz/download/'+this.quizId, { responseType: 'blob' })
  //   .subscribe((blob: Blob) => {
  //     const url = window.URL.createObjectURL(blob);
  //     const a = document.createElement('a');
  //     a.href = url;
  //     a.download = 'cropdata.csv';
  //     document.body.appendChild(a);
  //     a.click();
  //     document.body.removeChild(a);
  //     console.log(blob);
  //   });
  // }
}
