import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-view-department',
  templateUrl: './view-department.component.html',
  styleUrls: ['./view-department.component.css']
})
export class ViewDepartmentComponent implements OnInit{

  constructor(private dep:DepartmentService,private router:Router,private year:YearService){}
  departments:any=[];
  updateDepId:any=0;

  ngOnInit():void{

    this.getDepartment();
  }

getDepartment()
{
  this.dep.getdepartment().subscribe((data:any)=>{
    this.departments = data;
    console.log(data.departmentName);
    console.log(data);
  },
  (error)=>{
    console.log("Error");
    console.log(error);
  });
}
  deleteDepartmemnt(id:number){
    // console.log(id);
    // this.dep.deleteDepartment(id).subscribe((data:any)=>{
    // console.log(data);
    // this.getDepartment();
    // })

    Swal.fire({
      title: 'Are You Sure?',
      text: 'You will  not be able to recover deleted record! ',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it!',
      cancelButtonText: 'No,Keep it'
    }).then((result)=>{
      if(result.value){
        console.log(id);
        this.dep.deleteDepartment(id).subscribe((data:any)=>{
          console.log(data);
          this.getDepartment();
         })
      }
    })

  }
  
getYearByDepartment(department:any){
  console.log(department);
  console.log(department.departmentId);
  this.year.getYearByDepId(department.departmentId).subscribe((data:any)=>{
    console.log(data);
    
  })

this.router.navigate(['admin/department/'+department.departmentId])
}

updateDepartment(department:any){
  console.log(department);
  
  this.router.navigate(['/admin/update-department/'+department.departmentId]);
}
  

}
