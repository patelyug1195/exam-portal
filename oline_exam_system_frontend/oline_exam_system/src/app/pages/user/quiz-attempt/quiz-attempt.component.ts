import { Component, OnInit, ViewChild } from '@angular/core';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { QuizService } from 'src/app/services/quiz.service';
import { StuQueAnsService } from 'src/app/services/stu-que-ans.service';

@Component({
  selector: 'app-quiz-attempt',
  templateUrl: './quiz-attempt.component.html',
  styleUrls: ['./quiz-attempt.component.css']
})
export class QuizAttemptComponent implements OnInit{

  displayedColumns:string[]=['quizname','starttime','endtime','noOfQueAtemp','totalQue','correctAns','obtainMarks','totalQuizMarks','passingmarks','resultstatus']
  user:any={};
  dataSource!: MatTableDataSource<any>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private stuQueAnsService:StuQueAnsService){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    this.getAttempt();
  }

  getAttempt(){
    this.stuQueAnsService.getAttemptedByStudentId(this.user.studentId).subscribe((data:any)=>{
      console.log(data);
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    })
  }
}
