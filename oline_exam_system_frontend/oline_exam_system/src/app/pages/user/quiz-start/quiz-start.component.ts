import { DOCUMENT, DatePipe, LocationStrategy } from '@angular/common';
import { Component, Inject, OnInit, OnDestroy } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { forkJoin, ObservableInput, of, switchMap } from 'rxjs';
import { QuestionService } from 'src/app/services/question.service';
import { QuizService } from 'src/app/services/quiz.service';
import { StuQueAnsService } from 'src/app/services/stu-que-ans.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-quiz-start',
  templateUrl: './quiz-start.component.html',
  styleUrls: ['./quiz-start.component.css']
})
export class QuizStartComponent implements OnInit, OnDestroy{

  quizId:any=''
  questions:any=[];

  user:any={};
  quiz:any={};
  result:any={};

  quizStartDate:any='';
  quizStarttime:any='';
  quizEndDate:any='';
  quizEndTime:any='';
  noOfQuestionAttempt:any=0;
  noOfAnswerCorrect:any=0;
  maxMarks:any=0;
  obtainMarks:number=0;

  stuQueAnsList:any=[];

  studentQuiz:any={
    noOfQuestionAttempt:'',
    noOfAnswerCorrect:'',
    obtainMarks:'',
    resultStatus:'',
    quizStarttime:'',
    quizEndtime:'',
    student:'',
    quiz:'',
    tabSwitchCount:0
  }

  isSubmit = false;

  answerData:any='';
  questionMarks:any=0;

  timer:any='';
  endtimer:any='';
  starttimer:any='';
  endTimerDate:any='';
  startTimerDate:any='';

  // ===== TAB SWITCH DETECTION =====
  tabSwitchCount = 0;
  maxWarnings = 2;

   constructor(private locationSt:LocationStrategy, private route:ActivatedRoute, 
    private queService:QuestionService, private stuQueAnsService:StuQueAnsService,
    private datepipe: DatePipe,private quizService:QuizService,private router:Router,
    @Inject(DOCUMENT) private document: Document,){}

  ngOnInit():void{

    this.quizId = this.route.snapshot.params['quizId'];
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);

    this.preventBackButton();  //back button disable

    this.getQuestionByQuizId();
    this.getQuizById();
    this.disableRightClick();
    this.quizStartDate = this.datepipe.transform((new Date), 'yyyy-MM-dd');
    this.quizStarttime = this.datepipe.transform((new Date),'HH:mm:ss');
    console.log(this.quizStartDate + 'T' + this.quizStarttime);

    // Tab switch listener register karo
    window.document.addEventListener('visibilitychange', this.handleVisibilityChange);

  }

  ngOnDestroy(): void {
    window.document.removeEventListener('visibilitychange', this.handleVisibilityChange);
  }

  // ===== TAB SWITCH HANDLER =====
  handleVisibilityChange = () => {
    if (window.document.hidden && !this.isSubmit) {
      this.tabSwitchCount++;

      if (this.tabSwitchCount <= this.maxWarnings) {
        Swal.fire({
          icon: 'warning',
          title: `Warning ${this.tabSwitchCount}/2`,
          text: 'Do not switch tabs during the exam! Quiz will auto-submit on the 3rd attempt.',
          timer: 4000,
          showConfirmButton: true
        });
      } else {
        // 3rd baar tab switch -> lock karo, submission background mein bhejo,
        // pehle alert dikhao, aur alert band hone ke BAAD Result page pe navigate karo
        this.isSubmit = true;
        this.attemptFinalSubmit(0);

        Swal.fire({
          icon: 'error',
          title: 'Quiz Auto-Submitted',
          text: 'Your quiz was submitted automatically due to repeated tab switching.',
          timer: 3000,
          showConfirmButton: false,
          allowOutsideClick: false
        }).then(() => {
          this.router.navigate(['user/quiz/' + this.quizId + '/result']);
        });
      }
    }
  };

  // ===== Quiz data load hone tak wait karta hai, phir hi submission bhejta hai =====
  // (Race condition avoid karne ke liye - agar tab-switch bahut jaldi ho jaye,
  //  to getQuizById() ka response abhi tak nahi aaya ho sakta)
  attemptFinalSubmit(retryCount: number){
    if (!this.quiz || !this.quiz.quizId) {
      if (retryCount < 20) {
        setTimeout(() => {
          this.attemptFinalSubmit(retryCount + 1);
        }, 500);
      } else {
        console.log('Quiz data never loaded - cannot submit');
      }
      return;
    }
    this.finalSubmitQuiz();
  }

  preventBackButton(){
    history.pushState(null,"",location.href);
    this.locationSt.onPopState(()=>{
      history.pushState(null,"",location.href);
    });
  }

  getQuestionByQuizId(){
    this.queService.getByQuizId(this.quizId).subscribe((data:any)=>{
      this.questions=data;
      this.questions.forEach((q:any) => {
        q['givenAnswer']='';        
      });
    },
    (error)=>{
      console.log(error);
      console.log("Error");
    });
  }

  getQuizById(){
    this.quizService.getQuizById(this.quizId).subscribe((data:any)=>{
      this.quiz=data;
      this.countDownTimmer();          //timmer
    });
    
  }

  submitQuiz(){
    Swal.fire({
      title: 'Do you want to submit the quiz?',
      showCancelButton: true,
      confirmButtonText: 'Submit',
      icon:'question'
    }).then((result) => {
      if (result.isConfirmed) {

        this.isSubmit = true;
        this.finalSubmitQuiz();            //call submit quiz function

      } else if (result.isDenied) {
        Swal.fire('Changes are not saved', '', 'info')
      }
    })

  }

  finalSubmitQuiz() {
    const observables: ObservableInput<any>[] = [];
    let df=false;
    this.questions.forEach((q: any) => {
      // console.log(q);
      if (q.givenAnswer !== '') {
        this.noOfQuestionAttempt++;
  
        q.answer.forEach((ans: any) => {
                if (q.givenAnswer == ans.answerId && ans.isCorrect) {
                  this.noOfAnswerCorrect++;
                  this.questionMarks = q.questionMarks;
                }
              });

              // Set student and question
            const currentStuQueAns = {
              question: q,
              answer: {
                answerId:q.givenAnswer,
              },
              student: this.user,
              questionMarks: this.questionMarks,
            };
            console.log(currentStuQueAns);

            this.stuQueAnsList.push(currentStuQueAns);
            this.questionMarks = 0;
      }
    });
  
    // console.log("attempted: "+this.noOfQuestionAttempt);
    // console.log("Correct: "+this.noOfAnswerCorrect);
    // console.log(this.stuQueAnsList);

    // ===== Agar koi bhi answer select nahi hua (list khali hai), =====
    // ===== to seedha quiz-submit (0 marks/FAIL) pe jao, empty-array wali =====
    // ===== request bhejne se backend crash ho sakta hai =====
    if (this.stuQueAnsList.length === 0) {
      this.finishStudentQuizSubmission();
      return;
    }

    this.stuQueAnsService.addStuQueAns(this.stuQueAnsList).subscribe((data:any)=>{
      console.log(data);
      // console.log("done sqa");

      this.finishStudentQuizSubmission();

      },
      (error)=>{
        console.log(error);
        console.log("error");
      });
  }

  private finishStudentQuizSubmission(){
      this.quizEndDate = this.datepipe.transform(new Date(), 'yyyy-MM-dd');
      this.quizEndTime = this.datepipe.transform(new Date(), 'HH:mm:ss');
  
      this.studentQuiz.noOfQuestionAttempt = this.noOfQuestionAttempt;
      this.studentQuiz.noOfAnswerCorrect = this.noOfAnswerCorrect;
      this.studentQuiz.quizStarttime = this.quizStartDate + 'T' + this.quizStarttime;
      this.studentQuiz.quizEndtime = this.quizEndDate + 'T' + this.quizEndTime;
      this.studentQuiz.student = this.user;
      this.studentQuiz.quiz = this.quiz;
      this.studentQuiz.tabSwitchCount = this.tabSwitchCount;
      console.log(this.studentQuiz);

      this.stuQueAnsService.addStuQuiz(this.studentQuiz).subscribe((data:any)=>{
        console.log(data);
        // console.log("done SQ");

        // Agar manual submit ya timer-expiry se aaya hai, to yahan se navigate karo.
        // Tab-switch case mein navigation already ho chuka hoga (handleVisibilityChange mein).
        if (this.router.url.indexOf('/result') === -1) {
          this.router.navigate(['user/quiz/' + this.quizId + '/result']);
        }
      },
      (error)=>{
        console.log(error);
        console.log("error");
      });
  }
  


  countDownTimmer(){
    this.endtimer = this.datepipe.transform(this.quiz.endTime, 'yyyy-MM-ddTHH:mm:ss', 'UTC');
    this.starttimer = this.datepipe.transform((new Date), 'yyyy-MM-ddTHH:mm:ss'); //start time

    // Create Date objects from the converted timestamps
    this.endTimerDate = new Date(this.endtimer).getTime();
    this.startTimerDate = new Date(this.starttimer).getTime();

    this.timer = (this.endTimerDate - this.startTimerDate)/1000;
    // console.log(this.timer);

    let t = window.setInterval(()=>{
     if(this.timer<=0){

      clearInterval(t);
      // this.isSubmit = true;
      if(!this.isSubmit){

        this.isSubmit = true;
        this.finalSubmitQuiz();       // quiz submit if timer end
       
        Swal.fire({
          position: 'center',
          icon: 'success',
          title: 'Your Quiz has been Submitted',
          showConfirmButton: false,
          timer: 4000
        });             
      }             
        
      }
      else{
        this.timer--;
      }
    },1000);

  }

  getFormttedTime(){
    let mm = Math.floor(this.timer/60);
    let ss = this.timer-mm*60;
    return `${mm} min : ${ss} sec`;
  }


  getResult(){
    this.stuQueAnsService.getResultByStudentIdAndQuizId(this.user.studentId,this.quizId).subscribe(
      (data:any)=>{
        console.log(data);
        this.result = data;
      }
    )
  }

  disableRightClick() {
    this.document.addEventListener('contextmenu', (event) =>
      event.preventDefault()
    );
  }

}