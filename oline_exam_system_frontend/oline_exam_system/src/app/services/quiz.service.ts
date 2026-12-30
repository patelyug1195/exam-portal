import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class QuizService {

  constructor(private http:HttpClient) { }

  url = "http://localhost:8080/quiz/";

  public addQuiz(quiz:any){
    return this.http.post('http://localhost:8080/quiz/',quiz);
  }

  public getAllQuiz(){
    return this.http.get('http://localhost:8080/quiz/');
  }

  public getActiveQuizBetweenDate(){
    return this.http.get('http://localhost:8080/quiz/quizlist')
  }

  public deleteQuiz(quizId:number){
    return this.http.delete('http://localhost:8080/quiz/'+quizId);
  }

  public getQuizById(quizId:number){
    return this.http.get('http://localhost:8080/quiz/'+quizId);
  }

  public updateQuiz(quiz:any){
    return this.http.put('http://localhost:8080/quiz/'+quiz.quizId, quiz);
  }

  public getQuizBySubjectId(subjectId:number){
    return this.http.get('http://localhost:8080/quiz/subject/'+subjectId);
  }

  public getQuizByYearId(yearId:number){
    return this.http.get('http://localhost:8080/quiz/year/'+yearId);
  }

  //count quiz
  public countQuiz(){
    return this.http.get(`${this.url}`+"count-quiz");
  }
}
