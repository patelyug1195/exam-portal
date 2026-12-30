import { Component, OnInit, ViewChild } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';
import { QuizInfoComponent } from '../quiz-info/quiz-info.component';
import { MatDialog } from '@angular/material/dialog';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';
import { DatePipe } from '@angular/common';

@Component({
  selector: 'app-quiz-details',
  templateUrl: './quiz-details.component.html',
  styleUrls: ['./quiz-details.component.css']
})
export class QuizDetailsComponent implements OnInit {

  quizes:any=[]
  updatedDate:any='';
  updatedTime:any='';
  year:any='';
  currentTime:any='';
  currentTimeDate:any='';
  startTimeDate:any='';

  displayedColumns:string[]=['quizname','subject','starttime','endtime','year', 'active','question','action','attempt']
  dataSource!: MatTableDataSource<any>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  
  constructor(private quizService:QuizService,private router:Router,private yearService:YearService,
    private dialog:MatDialog,private route:ActivatedRoute,private datepipe: DatePipe){}

  ngOnInit(): void{
    this.getAllQuiz();
    this.currentTime = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss'); 
  }

  getAllQuiz(){
    this.quizService.getAllQuiz().subscribe((data:any)=>{
      this.quizes = data;
      console.log(data);
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    });
  }

  // ===== Active/Inactive dynamically calculate karta hai (timezone-safe) =====
  isQuizActive(quiz: any): boolean {
    if (!quiz || !quiz.startTime || !quiz.endTime) {
      return false;
    }

    try {
      const startTimeFormatted = this.datepipe.transform(quiz.startTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');
      const endTimeFormatted = this.datepipe.transform(quiz.endTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');
      const currentTimeFormatted = this.datepipe.transform(new Date(), 'yyyy-MM-ddTHH:mm:ss');

      if (startTimeFormatted && endTimeFormatted && currentTimeFormatted) {
        return currentTimeFormatted >= startTimeFormatted && currentTimeFormatted <= endTimeFormatted;
      }
    } catch (e) {
      console.error('Error calculating isQuizActive:', e);
    }

    // Fallback: standard epoch comparison
    try {
      const now = Date.now();
      const start = new Date(quiz.startTime).getTime();
      const end = new Date(quiz.endTime).getTime();
      if (!isNaN(start) && !isNaN(end)) {
        return now >= start && now <= end;
      }
    } catch (e) {}

    return false;
  }

  deleteQuiz(quiz:any){
    Swal.fire({
      title: 'Want to delete quiz?',
      text: 'You will not be able to recover deleted record!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it!',
      cancelButtonText: 'No, keep it'
    }).then((result)=>{
      if(result.value){
        this.quizService.deleteQuiz(quiz.quizId).subscribe((data:any)=>{
          console.log(data);
          Swal.fire('Deleted!', 'The quiz has been deleted.', 'success');
          this.getAllQuiz();
        });
      }
    });
  }

updateQuiz(quiz:any){
  console.log(quiz);
  if(quiz.startTime < this.currentTime){
    Swal.fire('Warning', 'You can\'t update the quiz because the start time of the quiz has ended.','warning');
  }
  else{
    this.router.navigate(['/admin/update-quiz/'+quiz.quizId]);
  }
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
    this.getAllQuiz();
  });
}

}