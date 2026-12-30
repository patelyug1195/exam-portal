import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-year',
  templateUrl: './add-year.component.html',
  styleUrls: ['./add-year.component.css']
})
export class AddYearComponent implements OnInit {

  constructor(private dep:DepartmentService,private snack:MatSnackBar,private year:YearService,
    private router:Router){}

  departments:any=[];
  years:any=["1st Year", "2nd Year", "3rd Year", "4th Year"];
  yearData={
    year:'',
    department:null
  }

  ngOnInit():void{

    this.getDepartment();
  }

  addYear(){

    console.log(this.yearData);
    if(this.yearData.year.trim()=='' || this.yearData.year==null){

      this.snack.open('Year name Required..!!','',{
        duration: 3000,
      });
      return;
    }

    //validatioon...

    //call server
    this.year.addYear(this.yearData).subscribe((data:any)=>{
      console.log(data);
      Swal.fire('Success','Year is added','success');
      this.router.navigate(['/admin/year-details']);

    },
    (error)=>{
      console.log(error);
      console.log("Error");
      Swal.fire('Error!!',error.error,'warning');
    });

  }

  getDepartment()
{
  this.dep.getdepartment().subscribe((data:any)=>{
    this.departments = data;
    console.log(data);
  },
  (error)=>{
    console.log("Error");
    console.log(error);
  });

}
}
