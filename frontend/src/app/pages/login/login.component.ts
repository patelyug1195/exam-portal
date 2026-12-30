import { Component } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Router } from '@angular/router';
import { LoginService } from 'src/app/services/login.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  constructor(private snack:MatSnackBar,private loginService:LoginService,private router:Router){
    
  }

  hide = true;

loginData={
  username:'',
  password:''
}

formSubmit(){
  // console.log("login button click");

  if(this.loginData.username.trim()=='' || this.loginData.username==null){

    this.snack.open('Username is required !!','',{
      duration: 3000,
    })
    return;
  }

  if(this.loginData.password.trim()=='' || this.loginData.password==null){

    this.snack.open('Password is required !!','',{
      duration: 3000,
    })
    return;
  }

  this.loginService.generateToken(this.loginData).subscribe((data:any) =>{
    console.log("sucess");
    console.log(data);

    //login.....
    this.loginService.loginUser(data.token);

    this.loginService.getCurrentUser().subscribe((user:any)=>{
      this.loginService.setUser(user);
      console.log(user);

      // redirect role base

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
        this.loginService.logout();
      }

    })

  },
  (error)=>{
    console.log("Error");
    console.log(error);
    this.snack.open("Invalid Details...!! please fill corret details" ,'',{
      duration:3000,
    })
  }
  );
}

}
