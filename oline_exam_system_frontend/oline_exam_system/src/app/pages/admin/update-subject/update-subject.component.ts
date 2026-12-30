import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Route, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-subject',
  templateUrl: './update-subject.component.html',
  styleUrls: ['./update-subject.component.css']
})
export class UpdateSubjectComponent implements OnInit{

  departments:any=[];
  years:any=[];
  subjectData:any=[];
  selectedDep:any='';
  selectedYear:any='';

  // {
  //   subjectName:'',
  //   subjectDesc:'',
  //   yearId:0,
  //   department:null
  // }

  constructor(private depService:DepartmentService,private yearService:YearService,private subjectService:SubjectService,
    private route:ActivatedRoute,private router:Router){}

  ngOnInit():void{

    this.getDepartment();
    this.getSubjectById();
    // this.onDepartmentSelected();
    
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

getSubjectById(){
  this.subjectService.getSubjectById(this.route.snapshot.params['subjectId']).subscribe((data:any)=>{
    console.log(data);
    this.subjectData=data;
    this.selectedDep = data.department.departmentId;
    this.selectedYear=data.yearId;
    this.onDepartmentSelected();
  });

}

onDepartmentSelected(){

  // console.log(event.target);
  console.log(this.selectedDep);
  this.yearService.getYearByDepId(this.selectedDep).subscribe((data:any)=>{
    console.log(data);
    this.years=data;
  });
}

onYearChange(event:any){
  console.log(event.value);
}

formSubmit(subject:any){
  subject.department.departmentId=this.selectedDep;
  this.subjectService.updateSubject(subject).subscribe((data:any)=>{
    console.log(data);
    Swal.fire('Success !!','Subject Update successfuly','success');
    this.router.navigate(['admin/subject-details']);
  },
  (error)=>{
    Swal.fire('Error',error.error,'warning');
  });
  
  


}

}
