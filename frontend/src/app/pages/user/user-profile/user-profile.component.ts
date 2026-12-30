import { Component, OnInit } from '@angular/core';
import { StudentService } from 'src/app/services/student.service';

@Component({
  selector: 'app-user-profile',
  templateUrl: './user-profile.component.html',
  styleUrls: ['./user-profile.component.css']
})
export class UserProfileComponent implements OnInit{

  user:any={}
  
  constructor(private stuService:StudentService){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    
  }

// getStudentById(){
//   this.stuService.getStudentById(this.user.studentId).subscribe((data:any)=>{
//     console.log(Student)
//   })
// }

}
