import { Component, OnInit } from '@angular/core';
import { StudentService } from 'src/app/services/student.service';

@Component({
  selector: 'app-admin-profile',
  templateUrl: './admin-profile.component.html',
  styleUrls: ['./admin-profile.component.css']
})
export class AdminProfileComponent implements OnInit{

  
  user:any={}
  
  constructor(private stuService:StudentService){}

  ngOnInit():void{
    this.user = localStorage.getItem('user');
    this.user = JSON.parse(this.user);
    
  }
}
