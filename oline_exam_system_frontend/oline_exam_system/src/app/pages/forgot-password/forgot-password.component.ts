import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { StudentService } from 'src/app/services/student.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-forgot-password',
  templateUrl: './forgot-password.component.html',
  styleUrls: ['./forgot-password.component.css']
})
export class ForgotPasswordComponent implements OnInit{

  email:any='';
  username:any='';
  constructor(private stuService:StudentService,private router:Router,private httpClient:HttpClient){}

  ngOnInit():void{
  }

onSubmit(){
  
  this.stuService.forgotPassword(this.username).subscribe((data:any)=>{
    Swal.fire('Success','Please check your registered email Id','success');
    this.router.navigate(['/login']);
  });

//   let formData = new FormData();
//   formData.append("username",this.username);

//   this.httpClient.request('PUT', 'http://localhost:8080/forgot-password'+formData, { 
//   body: formData, 
//   responseType: 'text' 
// }).subscribe(
//   (response:any) => {
//     Swal.fire('Success','Please check your registered email Id','success');
//     this.router.navigate(['/login']);
//   });

}

}
