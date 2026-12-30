import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-subject',
  templateUrl: './add-subject.component.html',
  styleUrls: ['./add-subject.component.css']
})
export class AddSubjectComponent implements OnInit{

  departments:any=[];
  years:any=[];
  subjectData:any={
    subjectName:'',
    subjectDesc:'',
    yearId:0,
    department:null
  }
constructor(private subjectService:SubjectService,private depService:DepartmentService,
  private yearService:YearService,private snack:MatSnackBar,private router:Router){}

ngOnInit():void{

  this.getDepartment();
  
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
  this.yearService.getYearByDepId(this.subjectData.department.departmentId).subscribe((data:any)=>{
    this.years=data;
  });
}

formSubmit(){
  console.log(this.subjectData);
  // if(this.subjectData.subjectName.trim()=='' || this.subjectData.subjectName==null){
  //   this.snack.open("Subject Name Required !! ",'',{
  //     duration:3000
  //   });
  //   return;
  // }

  // if(this.subjectData.department.trim()=='' || this.subjectData.department==null){
  //   this.snack.open("please select department !! ",'',{
  //     duration:3000
  //   });
  //   return;
  // }

  this.subjectService.addsubject(this.subjectData).subscribe((data:any)=>{
    // this.subjectData=data;
    console.log(data);
    Swal.fire('Success !!','Subject added successfuly','success');
    this.router.navigate(['/admin/subject-details'])
  },
  (error)=>{
    Swal.fire('Error',error.error,'warning');
  })

}

}
