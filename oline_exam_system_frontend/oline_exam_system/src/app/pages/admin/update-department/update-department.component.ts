import { Component, OnInit } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-department',
  templateUrl: './update-department.component.html',
  styleUrls: ['./update-department.component.css']
})
export class UpdateDepartmentComponent implements OnInit{

  department={
    departmentName:'',
    departmentDesc: ''
  };

  constructor(private route:ActivatedRoute,private depService:DepartmentService,
    private snack:MatSnackBar,private router:Router){}

  ngOnInit():void{

    console.log(this.route.snapshot.params['departmentId']);
    this.getDepartmentById();
  }

  getDepartmentById(){
    this.depService.getDepartmentById(this.route.snapshot.params['departmentId']).subscribe((data:any)=>{
      console.log(data);
      this.department=data;
      
    });
  }

  // updateDep(){
  //   console.log(this.route.snapshot.params['departmentId']);
  //   // this.depService.updateDepartment(this.route.snapshot.params['departmentId']).subscribe
  // }

  formSubmit(department:any){
    // console.log(department);
    this.depService.updateDepartment(this.route.snapshot.params['departmentId'],department).subscribe((data:any)=>{
      console.log(data);
      Swal.fire('Success !!','Department Update successfuly','success');
      this.router.navigate(['admin/department']);
    });
    // this.router.navigate(['admin/department']);
    
  }
  
}
