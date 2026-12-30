import { Component } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { QuizService } from 'src/app/services/quiz.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-quiz',
  templateUrl: './update-quiz.component.html',
  styleUrls: ['./update-quiz.component.css']
})
export class UpdateQuizComponent {
  departments:any=[];
  years:any=[];
  subjects:any=[];
  quizData:any=[];
  selectedDep:any='';
  selectedYear:any='';
  selectedSub:any='';
  isLoading=false;
  startDate:any='';
  sDate:any='';
  sMonth:any='';
  sYear:any='';
  sHours:any='';
  sMinutes:any='';
  sSecond:any='';

  endDate:any='';
  eDate:any='';
  eMonth:any='';
  eYear:any='';
  eHours:any='';
  eMinutes:any='';
  eSecond:any='';

  constructor(private depService:DepartmentService, private yearService:YearService,private subService:SubjectService,
    private snack:MatSnackBar, private quizService:QuizService,
    private route:ActivatedRoute, private router:Router){}

  ngOnInit():void{
    this.getDepartment()
    this.getQuizById(this.route.snapshot.params['quizId']);
  }

  getDepartment()
{
  this.depService.getdepartment().subscribe((data:any)=>{
    this.departments = data;
    console.log(data);
  },
  (error)=>{
    console.log("Error");
    console.log(error);
  });

}

onDepartmentSelected(){
  this.yearService.getYearByDepId(this.selectedDep).subscribe((data:any)=>{
    this.years=data;
  });
}
onYearSelected(){
  this.subService.getSubjectByYearId(this.selectedYear).subscribe((data:any)=>{
    this.subjects = data;
  });
}


getQuizById(quiz:any){
  this.quizService.getQuizById(this.route.snapshot.params['quizId']).subscribe((data:any)=>{
    this.quizData = data;
    console.log(data);
    this.selectedDep= data.subject.department.departmentId;
    this.selectedYear = data.subject.yearId;
    this.selectedSub = data.subject.subjectId;
    this.onDepartmentSelected();
    this.onYearSelected();

    // get start-time----------------------
    this.startDate = new Date(data.startTime);
    this.sDate = this.startDate.getDate();
    if(this.sDate<10){
      this.sDate = "0"+this.sDate;
    }

    this.sMonth = this.startDate.getMonth() +1;
    if(this.sMonth<10){
      this.sMonth = "0" + this.sMonth;
    }
    // console.log(this.sMonth);
    this.sYear = this.startDate.getFullYear();
    // console.log(this.sYear);

    this.sHours = this.startDate.getUTCHours();
    if(this.sHours < 10){
      this.sHours = "0" + this.sHours;
    }
    
    this.sMinutes = this.startDate.getUTCMinutes();
    if(this.sMinutes< 10){
      this.sMinutes = "0" + this.sMinutes;
    }
    
    this.quizData.startTime = this.sYear + "-" +this.sMonth + "-" + this.sDate + "T" + this.sHours +":"+this.sMinutes;
    console.log(this.quizData.startTime);

    // get end-time--------------------
    this.endDate = new Date(data.endTime);
    this.eDate = this.endDate.getDate();
    if(this.eDate<10){
      this.eDate = "0"+this.eDate;
    }
    // console.log(this.eDate);
    this.eMonth = this.endDate.getMonth() +1;
    if(this.eMonth<10){
      this.eMonth = "0" + this.eMonth;
    }
    // console.log(this.eMonth);

    this.eYear = this.endDate.getFullYear();
    console.log(this.eYear);

    this.eHours = this.endDate.getUTCHours();
    if(this.eHours < 10){
      this.eHours = "0" + this.eHours;
    }
    // console.log(this.eHours);
    
    this.eMinutes = this.endDate.getUTCMinutes();
    if(this.eMinutes< 10){
      this.eMinutes = "0" + this.eMinutes;
    }
    // console.log(this.eMinutes);

    // 2023-03-17T12:00
    this.quizData.endTime =this.eYear+"-"+this.eMonth+"-"+this.eDate+"T"+this.eHours+":"+this.eMinutes;
    console.log(this.quizData.endTime);


  });
}

formSubmit(quiz:any){
  console.log(quiz);
  quiz.subject.subjectId= this.selectedSub; 
  quiz.subject.yearId = this.selectedYear;
  quiz.subject.department.departmentId = this.selectedDep;
  
  this.quizService.updateQuiz(quiz).subscribe((data:any)=>{
    console.log(data);
    Swal.fire('success','Quiz Updated Successfully',"success");
    this.router.navigate(['/admin/quiz-details']);
  },
  (error)=>{
    Swal.fire({
      position: 'center',
      icon: 'warning',
      title: error.error,
      showConfirmButton: false,
      timer: 3000
    }); 
  });
}

selectedDate1:any='';
selectedDate2:any='';
onChange1(value:any){
  var todate:any = new Date().getTime();
  this.selectedDate1 = this.quizData.startTime
  this.selectedDate1 = new Date(value).getTime();

  if(this.selectedDate1 < todate){
    this.quizData.startTime=""
    this.snack.open(" Not select a previous a time !! ",'',{
      duration:3000
    });
  }
}

onChange2(value:any){
  var todate:any = new Date(this.quizData.startTime ).getTime();
  this.selectedDate2 = this.quizData.endTime
  this.selectedDate2 = new Date(value).getTime();

  if(this.quizData.startTime == ""){
    this.quizData.endTime=""
    this.snack.open(" Please select a start time !! ",'',{
      duration:3000
    });
  }

  if(this.selectedDate2 < todate){
    this.quizData.endTime=""
    this.snack.open(" Not select a previous a time !! ",'',{
      duration:3000
    });
  }
  // console.log(todate);
  // console.log(this.selectedDate);
}

}
