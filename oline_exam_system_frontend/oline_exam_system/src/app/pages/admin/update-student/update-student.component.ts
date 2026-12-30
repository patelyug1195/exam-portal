import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { StudentService } from 'src/app/services/student.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-student',
  templateUrl: './update-student.component.html',
  styleUrls: ['./update-student.component.css']
})
export class UpdateStudentComponent implements OnInit{

  departments:any=[];
  years:any=[];
  studentData:any=[];
  selectedDep:any='';
  selectedYear:any='';

  constructor(private depService:DepartmentService, private yearService:YearService, private route:ActivatedRoute,
    private stuService:StudentService,private router:Router){}

  ngOnInit():void{

    this.getDepartment();
    // console.log(this.route.snapshot.params['studentId']);
    this.getStudentById();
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

  getStudentById(){
    this.stuService.getStudentById(this.route.snapshot.params['studentId']).subscribe((data:any)=>{
      this.studentData=data;
      this.selectedDep=data.department.departmentId;
      this.selectedYear=data.year.yearId;
      console.log(data);
      this.onDepartmentSelected()
    });
  }

  

onDepartmentSelected(){
  this.yearService.getYearByDepId(this.selectedDep).subscribe((data:any)=>{
    this.years=data;
  });
}

  formSubmit(student:any){
    student.department.departmentId=this.selectedDep;
    student.year.yearId=this.selectedYear;
    student.year.department.departmentId = this.selectedDep;
    // console.log(studentData);
    this.stuService.updateStudent(student).subscribe((data:any)=>{
      console.log(data);
      Swal.fire('Success !!','Student Update successfuly','success');
      this.router.navigate(['/admin/student-details']);
    });
    
  }
}
