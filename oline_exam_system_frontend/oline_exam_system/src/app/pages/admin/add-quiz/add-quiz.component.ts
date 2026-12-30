import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { QuizService } from 'src/app/services/quiz.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2'
@Component({
  selector: 'app-add-quiz',
  templateUrl: './add-quiz.component.html',
  styleUrls: ['./add-quiz.component.css']
})
export class AddQuizComponent implements OnInit{

  todayDate:any='';
  departments:any=[];
  years:any=[];
  subjects:any=[];

  isLoading = false;
  
  quizData:any={
    quizName:'',
    quizDesc:'',
    maxMarks:0,
    noOfQue:0,
    startTime:'',
    endTime:'',
    passingMarks:0,
    subject:null,
  };

  constructor(private depService:DepartmentService, private yearService:YearService,private subService:SubjectService,
    private snack:MatSnackBar, private quizService:QuizService,private router:Router){}

  ngOnInit():void{
    this.getDepartment()
    this.pastDateTime()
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
  this.yearService.getYearByDepId(this.departments.departmentId).subscribe((data:any)=>{
    this.years=data;
  });
}
onYearSelected(){
  this.subService.getSubjectByYearId(this.years.yearId).subscribe((data:any)=>{
    this.subjects = data;
  })
}

formSubmit(quiz:any){
  if(this.quizData.quizName.trim() =='' || this.quizData.quizName == null){
    this.snack.open("Quiz name required !!",'',{
      duration: 3000,
    });
    return;
  }
  console.log(quiz);
  this.quizService.addQuiz(quiz).subscribe((data:any)=>{
    Swal.fire('success',"Quiz is added","success");
    console.log(data);
    this.isLoading = true;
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
    // console.log("Error");
    // console.log(error);
    // this.snack.open(error.error,'',{
    //   duration:3000,
    // });
  });
  
}

  pastDateTime(){
    var tDate:any = new Date();
    var date:any = tDate.getDate();
    if(date < 10){
      date = "0"+ date;
    }

    var month:any = tDate.getMonth() +1 ;
    if(month < 10){
      month = "0"+(month);
    }

    var year:any = tDate.getFullYear();
    var hours:any = tDate.getHours();
    var minutes:any = tDate.getMinutes();
    this.todayDate = year + "-" + month + "-" + date + "T" + hours + ":" + minutes;
    console.log(this.todayDate);
  }

  selectedDate1:any=''
  selectedDate2:any=''
  onChange1(value:any){
    var todate:any = new Date().getTime();
    this.selectedDate1 = new Date(value).getTime();
    if(this.selectedDate1 < todate){
      this.quizData.startTime=""
      this.snack.open(" Not select a previous a time !! ",'',{
        duration:3000
      });
    }
    
  }
  onChange2(value:any){
    var todate:any = new Date(this.selectedDate1).getTime();
    this.selectedDate2 = new Date(value).getTime();
    if(this.selectedDate1 == ""){
      this.quizData.endTime=""
      this.snack.open(" Please select first start time!! ",'',{
        duration:3000
      });
    }
    if(this.selectedDate2 < todate){
      this.quizData.endTime=""
      this.snack.open(" Not select a previous a time !! ",'',{
        duration:3000
      });
    }
    
  }
}