import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class YearService {

  constructor(private http:HttpClient) { }

  public getyears(){
    return this.http.get('http://localhost:8080/year/')
  }
  public getyear(yearId:number){
    return this.http.get('http://localhost:8080/year/'+yearId);
  }

  public getYearByDepId(departmentId:number){
    return this.http.get('http://localhost:8080/year/department/'+departmentId);
  }

  public addYear(year:any){
    return this.http.post('http://localhost:8080/year/',year);
  }

  public deleteYear(yearId:number){
    return this.http.delete('http://localhost:8080/year/'+ yearId);

  }

  public updateYear(yearId:number,year:any){
    return this.http.put('http://localhost:8080/year/'+yearId,year);
  }
}
