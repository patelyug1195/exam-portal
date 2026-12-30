import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class StuQueAnsService {

  url="http://localhost:8080/student_quiz/";
  constructor(private http:HttpClient) { }

  public getAnswerById(answerId:number){
   return this.http.get('http://localhost:8080/answer/'+answerId);
  }

  //post student que and ans table data
  public addStuQueAns(stuQueAns:any){
    return this.http.post('http://localhost:8080/student_que_ans/',stuQueAns);
  }

  // -------------------------StudentQuizService-----------------------

  public addStuQuiz(studentQuiz:any){
    return this.http.post('http://localhost:8080/student_quiz/',studentQuiz);

  }

  public getResultByStudentIdAndQuizId(studentId:number,quizId:number){
    return this.http.get('http://localhost:8080/student_quiz/'+studentId+'/'+quizId);
  }

  public getAttemptedByQuizId(quizId:number){
    return this.http.get('http://localhost:8080/student_quiz/'+quizId);
  }

  public getAttemptedOrNot(studentId:number,quizId:number){
    return this.http.get(`${this.url}`+"attempted/"+studentId +"/"+quizId);
  }

  public getAttemptedByStudentId(studentId:number){
    return this.http.get(`${this.url}`+"attempted/"+studentId);
  }

  //download csv
  public downloadCSVFile(quizId:number){
    return this.http.get(`${this.url}`+"download/"+quizId,{responseType:'blob'});

  }

}
