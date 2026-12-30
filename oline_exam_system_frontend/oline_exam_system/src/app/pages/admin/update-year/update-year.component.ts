import { Component } from '@angular/core';
import { ActivatedRoute, Route, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-year',
  templateUrl: './update-year.component.html',
  styleUrls: ['./update-year.component.css']
})
export class UpdateYearComponent {

  departments:any=[];
  years:any=["1st Year", "2nd Year", "3rd Year", "4th Year"];
  yearData={
    year:'',
    department:''
  }
  selectedDep:any='';

constructor(private depService:DepartmentService,private yearService:YearService,private route:ActivatedRoute,
  private router:Router){}

ngOnInit():void{

  this.getDepartment();
  this.getYearById();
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


getYearById(){
  this.yearService.getyear(this.route.snapshot.params['yearId']).subscribe((data:any)=>{
    this.yearData=data;
    // this.yearData.department=data.department.departmentId;
    this.selectedDep=data.department.departmentId;
    console.log(data);
  });
}

formSubmit(year:any){
  year.department.departmentId=this.selectedDep;
  this.yearService.updateYear(this.route.snapshot.params['yearId'],year).subscribe((data:any)=>{
    console.log(data);
    // console.log(this.selectedDep);
    Swal.fire('Success !!','Year Update successfuly','success');
    this.router.navigate(['/admin/year-details']);
  },
  (error)=>{
    Swal.fire('Error',error.error,'warning');
  });

  // this.router.navigate(['/admin/department/'+this.selectedDep]);
  
}

}
