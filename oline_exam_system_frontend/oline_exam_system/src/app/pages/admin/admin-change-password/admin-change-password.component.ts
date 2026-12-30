import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { StudentService } from 'src/app/services/student.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-admin-change-password',
  templateUrl: './admin-change-password.component.html',
  styleUrls: ['./admin-change-password.component.css']
})
export class AdminChangePasswordComponent {

  password:any='';
  changePassword:any={
    username:'',
    oldPassword:'',
    newPassword:''
  }

  hide=true
  hide1=true;
  confirm = false;
  user:any={}

  constructor(private snack:MatSnackBar,private stuService:StudentService,private router:Router,
    private httpClient:HttpClient){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    this.changePassword.username = this.user.username;
    console.log(this.changePassword);
  }

 onSubmit(){
  console.log(this.changePassword);

  if(this.password !== this.changePassword.newPassword){
    this.confirm = true;
  }
  
  if(this.password == this.changePassword.newPassword){
    this.confirm = false;
    this.httpClient.request('PUT', 'http://localhost:8080/student/change-password/'+this.changePassword.username, { 
  body: this.changePassword, 
  responseType: 'text' 
}).subscribe(
  (response:any) => {
    Swal.fire('Success !!','Password Change successfully','success');
    this.router.navigate(['/admin/profile/']);
  },
  (error) => {
    this.snack.open(error.error, '', {
      duration: 3000,
    });
    console.log(error);
  });
  }

  }
  
}
