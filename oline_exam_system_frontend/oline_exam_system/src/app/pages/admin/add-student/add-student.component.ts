import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { DepartmentService } from 'src/app/services/department.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';
import { UserService } from 'src/app/services/user.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-add-student',
  templateUrl: './add-student.component.html',
  styleUrls: ['./add-student.component.css']
})
export class AddStudentComponent implements OnInit {

  departments:any=[];
  years:any=[];
  
  hide = true;
  regex="^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$"

  studentData:any={
    firstName:'',
    lastName:'',
    username:'',
    email:'',
    phone:'',
    department:null,
    year:null
  }


  constructor(private depService:DepartmentService,private snack:MatSnackBar,
    private yearService:YearService,private userService:UserService,private  router:Router){}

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
  this.yearService.getYearByDepId(this.studentData.department.departmentId).subscribe((data:any)=>{
    this.years=data;
  });
}


formSubmit(){
  console.log(this.studentData);
  if(this.studentData.username == '' || this.studentData.username == null){
    this.snack.open('Username is required !!','',{
      duration: 3000,
    })
    return;
  }

  // if(this.studentData.password == '' || this.studentData.password == null){
  //   this.snack.open('Password is required !!','',{
  //     duration: 3000,
  //   })
  //   return;
  // }

  //add student(user)

  this.userService.addUser(this.studentData).subscribe((data:any)=>{
    console.log(data);
  
    Swal.fire('Success !!','Student added successfuly','success');
    this.router.navigate(['/admin/student-details']);
  },
  (error) => {
    console.log(error);
    // this.snack.open('User is Already Present','ok',{
    //   duration: 3000,
    // });
    Swal.fire({
      position: 'center',
      icon: 'warning',
      title: error.error,
      showConfirmButton: false,
      timer: 3000
    }); 
  });

  

}

}
