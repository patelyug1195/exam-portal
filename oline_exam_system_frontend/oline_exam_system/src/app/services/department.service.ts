import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class DepartmentService {

  url = "http://localhost:8080/department/"
  constructor(private http:HttpClient) { }

  //load all department
  public getdepartment(){
    return this.http.get(this.url)
  }

  //add new department
  public  addDepartment(department:any){
    return this.http.post('http://localhost:8080/department/',department);
  }

  //delete dep
  public deleteDepartment(departmentId:number){
    return this.http.delete('http://localhost:8080/department/'+departmentId);
  }

  //get dep by Id
  public getDepartmentById(departmentId:number){
    return this.http.get('http://localhost:8080/department/'+departmentId);
  }

  public updateDepartment(departmentId:number,department:any){
    return this.http.put('http://localhost:8080/department/'+departmentId,department);
  }

  //count department
  public countDepartment(){
    return this.http.get(`${this.url}`+"count-department")
  }
}
