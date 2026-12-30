import { Component,HostListener,Inject,OnInit,OnDestroy,ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import Swal from 'sweetalert2';
import { QuizInfoComponent } from '../quiz-info/quiz-info.component';
import { YearService } from 'src/app/services/year.service';
import { StudentService } from 'src/app/services/student.service';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { DOCUMENT, DatePipe } from '@angular/common';


@Component({
  selector: 'app-admin-home',
  templateUrl: './admin-home.component.html',
  styleUrls: ['./admin-home.component.css']
})
export class AdminHomeComponent implements OnInit, OnDestroy {

  activeStudent:any='';
  activeDepartment:any='';
  activeSubject:any='';
  activeQuiz:any = '';

  isLoading = true;
  currentTime:any='';
  
  displayedColumns:string[]=['quizname','subject','starttime','endtime','year', 'active','question','action','attempt']
  dataSource!: MatTableDataSource<any>;

  // Counter animation ke timers, taaki component band hone par unhe rok sakein
  private countTimers:any[] = [];
  private isDestroyed = false;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private quizService:QuizService,private router:Router,private depService:DepartmentService,
    private dialog:MatDialog,private route:ActivatedRoute,private stuService:StudentService,
    private subService:SubjectService, private datepipe: DatePipe){}

  ngOnInit(): void{
    this.getAllQuiz();
    this.countStudent();
    this.countDepartment();
    this.countSubject();
    this.countQuiz();
    // this.disableRightClick();
    this.currentTime = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss'); 
  }

  ngOnDestroy(): void {
    this.isDestroyed = true;
    this.countTimers.forEach((t:any) => clearInterval(t));
    this.countTimers = [];
  }

  getAllQuiz(){
    this.quizService.getActiveQuizBetweenDate().subscribe((data:any)=>{
      console.log(data);
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
      setTimeout(() => {
        this.isLoading = false;
      }, 2000);
    });
  }

  deleteQuiz(quizId:number){
    Swal.fire({
      title: 'Are You Sure?',
      text: 'You will  not be able to recover deleted record! ',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it!',
      cancelButtonText: 'No,Keep it'
    }).then((result)=>{
      if(result.value){
        console.log(quizId);
        this.quizService.deleteQuiz(quizId).subscribe((data:any)=>{
          console.log(data);
          this.getAllQuiz();
        });
      }
    });
  }

updateQuiz(quiz:any){
  console.log(quiz);
  this.router.navigate(['/admin/update-quiz/'+quiz.quizId]);
}

quizDetails(quiz:any){
  const dialogClose =this.dialog.open(QuizInfoComponent ,{
    data: {
      id:quiz
    },
    height:'300px',
    width:'400px',
  });

  dialogClose.afterClosed().subscribe((result:any) => {
    // console.log('The dialog was closed');
    this.router.navigate(['.'], { relativeTo: this.route });
    this.getAllQuiz();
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

// ===== Count-up animation (safe version) =====
// Pehle ka code sirf "==" se rukta tha aur pehle ++ karta tha, isliye jab target 0
// (ya null) hota tha to counter kabhi rukta hi nahi tha aur badhta hi rehta tha.
private animateCount(target:any, setValue:(value:number)=>void){
  const finalValue = Number(target) || 0;   // null / undefined / "" -> 0
  setValue(0);

  if (finalValue <= 0) {
    return;   // 0 dikhao aur ruk jao, koi interval nahi
  }

  let current = 0;
  const timer = setInterval(()=>{
    current++;
    setValue(current);
    if (current >= finalValue) {
      clearInterval(timer);
    }
  },70);
  this.countTimers.push(timer);
}

private startCountAfterDelay(target:any, setValue:(value:number)=>void){
  setTimeout(()=>{
    if (this.isDestroyed) {
      return;   // page chhod chuke hain, animation start mat karo
    }
    this.animateCount(target, setValue);
  }, 2000);
}

countStudent(){
  this.stuService.countStudent().subscribe((data:any)=>{
    this.startCountAfterDelay(data, (v:number) => { this.activeStudent = v; });
  });
}

countDepartment(){
  this.depService.countDepartment().subscribe((data:any)=>{
    this.startCountAfterDelay(data, (v:number) => { this.activeDepartment = v; });
  });
}

countSubject(){
  this.subService.countSubject().subscribe((data:any)=>{
    this.startCountAfterDelay(data, (v:number) => { this.activeSubject = v; });
  });
}

countQuiz(){
  this.quizService.countQuiz().subscribe((data:any)=>{
    console.log('COUNT_QUIZ_RAW_VALUE_FROM_BACKEND:', data);
    this.startCountAfterDelay(data, (v:number) => { this.activeQuiz = v; });
  });
}

// disableRightClick() {
//   this.document.addEventListener('contextmenu', (event) =>
//     event.preventDefault()
//   );
// }
}