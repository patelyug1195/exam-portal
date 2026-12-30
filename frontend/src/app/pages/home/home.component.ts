import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { LoginService } from 'src/app/services/login.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent {

  constructor(public loginService:LoginService,private router:Router){}

  onsubmit(){
    if(this.loginService.getUserRole()=="ADMIN"){
      //admin
      // window.location.href='/admin';
      this.router.navigate(['admin']);
    }
    else if(this.loginService.getUserRole()=="STUDENT"){
      //student
      // window.location.href='/user';
      this.router.navigate(['user']);
    }
    else{
      this.router.navigate(['/login'])
    }
  }

}
