import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class StudentService {

  constructor(private http:HttpClient) { }

  url = "http://localhost:8080/student";

  public getAllStudent(){
    return this.http.get('http://localhost:8080/student/');
  }

  public getStudentById(studentId:number){
    return this.http.get('http://localhost:8080/student/'+studentId);
  }

  public deleteStudent(studentId:number){
    return this.http.delete('http://localhost:8080/student/'+studentId);
  }
  
  public updateStudent(student:any){
    return this.http.put('http://localhost:8080/student/'+student.studentId,student);
  }

  //forgot-password
  public forgotPassword(username:any){
    
    let formData = new FormData();
    formData.append("username",username);
    return this.http.put('http://localhost:8080/forgot-password',formData);

  }

  //count student
  public countStudent(){
    return this.http.get(`${this.url}`+"/count-student")
  }
  //change password

  public changePassword(changePassword:any){
    return this.http.put('http://localhost:8080/student/change-password/'+changePassword.username,changePassword);
  }
}
