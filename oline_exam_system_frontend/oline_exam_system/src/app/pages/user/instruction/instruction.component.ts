import { DatePipe } from '@angular/common';
import { Component } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from 'src/app/services/quiz.service';
import { StuQueAnsService } from 'src/app/services/stu-que-ans.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-instruction',
  templateUrl: './instruction.component.html',
  styleUrls: ['./instruction.component.css']
})
export class InstructionComponent {

  quizId:any='';
  quiz:any={};
  user:any={};

  isDisabled:Boolean=false;

  starttime:any='';
  currenttime:any='';
  endtime:any;
  startTimeDate:any='';
  currentTimeDate:any='';
  endTimeDate:any='';

  attempted:any='';

  constructor(private route:ActivatedRoute,private quizService:QuizService, 
    private router:Router,private datepipe: DatePipe,private stuQueAnsService:StuQueAnsService,
    private snack:MatSnackBar){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    this.quizId = this.route.snapshot.params['quizId'];
    console.log(this.quizId);
    this.getQuizById();
    
  }

  getQuizById(){
    this.quizService.getQuizById(this.quizId).subscribe((data:any)=>{
      this.quiz = data;
      console.log(this.quiz);
      this.startDisable();
    });
  }

  startQuiz(){

    // Swal.fire({
    //   title: 'Do you want to start the quiz?',
    //   showCancelButton: true,
    //   confirmButtonText: 'Start',
    //   icon:'question'
    // }).then((result) => {
    //   if (result.isConfirmed) {

    //    this.router.navigate(['/quiz/start/'+this.quizId])

    //   } else if (result.isDenied) {
    //     Swal.fire('Changes are not saved', '', 'info')
    //   }
    // })

    this.stuQueAnsService.getAttemptedOrNot(this.user.studentId,this.quizId).subscribe((data:any)=>{
      Swal.fire({
        title: 'Do you want to start the quiz?',
        showCancelButton: true,
        confirmButtonText: 'Start',
        icon:'question'
      }).then((result) => {
        if (result.isConfirmed) {
  
         this.router.navigate(['/quiz/start/'+this.quizId])
  
        } else if (result.isDenied) {
          Swal.fire('Changes are not saved', '', 'info')
        }
      })
    },
    (error)=>{
      // this.snack.open(error.error, '', {
      //   duration: 3000,
      // });
      Swal.fire({
        position: 'center',
        icon: 'success',
        title: error.error,
        showConfirmButton: false,
        timer: 3000
      }); 
    });
    
  }

  startDisable(){

    this.starttime = this.datepipe.transform(this.quiz.startTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');
    this.currenttime = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss'); //start time
    this.endtime = this.datepipe.transform(this.quiz.endTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');

    // Create Date objects from the converted timestamps
    this.startTimeDate = new Date(this.starttime).getTime();
    this.currentTimeDate = new Date(this.currenttime).getTime();
    this.endTimeDate = new Date(this.endtime).getTime();

    // console.log("start:"+this.starttime)
    // console.log("current:"+this.currenttime);

    // console.log(this.startTimeDate);
    console.log("current :"+this.currentTimeDate);
    console.log("end: "+this.endTimeDate);

    if(this.currentTimeDate < this.startTimeDate){
      this.isDisabled = true;
    }
    if(this.currentTimeDate > (this.startTimeDate + 900000)){
      this.isDisabled = true;
    }
    if(this.currentTimeDate > this.endTimeDate){
      this.isDisabled = true;
    }
  }


}
