import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class SubjectService {

  constructor(private http:HttpClient) { }

  url ="http://localhost:8080/subject/";

  public addsubject(subject:any){
    return this.http.post('http://localhost:8080/subject/',subject);
  }

  public getAllSubject(){
    return this.http.get('http://localhost:8080/subject/');
  }

  public getSubjectById(subjectId:number){
    return this.http.get('http://localhost:8080/subject/'+subjectId)
  }

  public getSubjectByYearId(yearId:any){
    return this.http.get('http://localhost:8080/subject/year/'+yearId);
  }

  public deleteSubject(subjectId:number){
    return this.http.delete('http://localhost:8080/subject/'+subjectId);
  }

  public updateSubject(subject:any){
    return this.http.put('http://localhost:8080/subject/'+subject.subjectId,subject);
  }

  //count subject
  public countSubject(){
    return this.http.get(`${this.url}`+"count-subject");
  }
}
