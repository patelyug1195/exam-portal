import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class QuestionService {

  constructor(private http:HttpClient) { }

  public addQuestion(question:any){
    return this.http.post('http://localhost:8080/question/',question);
  }

  public getByQuizId(quizId:number){
    return this.http.get('http://localhost:8080/question/quiz/'+quizId);
  }

  public deleteQuestion(questionId:number){
    return this.http.delete('http://localhost:8080/question/'+questionId);
  }

  public updateQuestion(question:any){
    return this.http.put('http://localhost:8080/question/'+question.questionId,question);
   }
}
