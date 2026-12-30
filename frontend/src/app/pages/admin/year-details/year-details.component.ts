import { Component, OnInit, ViewChild } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';

@Component({
  selector: 'app-year-details',
  templateUrl: './year-details.component.html',
  styleUrls: ['./year-details.component.css']
})
export class YearDetailsComponent implements OnInit {
  years:any=[];
  departments:any=[];
  displayedColumns:string[]=['year','department','action'];
  dataSource!: MatTableDataSource<any>;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private yearService:YearService,private depService:DepartmentService,
    private subjectService:SubjectService,private router:Router){}

  ngOnInit():void{
    this.getAllyear();
    this.getDepartment();
  }

  getAllyear(){
    this.yearService.getyears().subscribe((data:any)=>{
      this.years = data;
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    })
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
  console.log(this.departments);
  // this.yearService.getYearByDepId(this.departments.departmentId).subscribe((data:any)=>{
  //   this.years=data;
  // });
}

deleteYear(yearId:number){
  Swal.fire({
    title: 'Are You Sure?',
    text: 'You will  not be able to recover deleted record! ',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonText: 'Yes, delete it!',
    cancelButtonText: 'No,Keep it'
  }).then((result)=>{
    if(result.value){
      console.log(yearId);
      this.yearService.deleteYear(yearId).subscribe((data:any)=>{
        console.log(data);
        this.getAllyear();
       })
      
    }
  })
}
  getSubjectByYearId(year:any){

    this.subjectService.getSubjectByYearId(year.yearId).subscribe((data:any)=>{
      console.log(data);
    })
    this.router.navigate(['admin/department/year/'+year.yearId])
  }

  updateYear(year:any){
    console.log(year);
    this.router.navigate(['/admin/update-year/'+year.yearId]);
  }

  applyFilter(event: Event) {
    const filterValue = (event.target as HTMLInputElement).value;
    console.log(filterValue);
    this.years.filter = filterValue.trim().toLowerCase();
  }

}
