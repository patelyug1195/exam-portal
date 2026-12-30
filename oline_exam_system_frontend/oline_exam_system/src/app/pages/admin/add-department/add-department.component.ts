import { Component } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-department',
  templateUrl: './add-department.component.html',
  styleUrls: ['./add-department.component.css']
})
export class AddDepartmentComponent {

  constructor(private dep:DepartmentService, private snack:MatSnackBar,private router:Router){}

  department={
    departmentName:'',
    departmentDesc: ''
  };

  formSubmit(){
    if(this.department.departmentName.trim()=='' || this.department.departmentName==null){
      this.snack.open("Department Name Required !! ",'',{
        duration:3000
      });
      return;
    }

    //add department

    this.dep.addDepartment(this.department).subscribe((data:any)=>{
      this.department.departmentName='',
      this.department.departmentDesc=''

      console.log(data);
      Swal.fire('Success !!','Department added successfuly','success');
      this.router.navigate(['/admin/department']);
    },
    (error)=>{
      console.log(error);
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
