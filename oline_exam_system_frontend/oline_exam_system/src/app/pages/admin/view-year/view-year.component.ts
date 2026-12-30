import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-view-year',
  templateUrl: './view-year.component.html',
  styleUrls: ['./view-year.component.css']
})
export class ViewYearComponent implements OnInit{

constructor(private yearService:YearService,private route:ActivatedRoute,
  private depService:DepartmentService,private router:Router,private subjectService:SubjectService){}
years:any=[]
departmentData:any=[];

ngOnInit():void{

  console.log(this.route.snapshot.params['departmentId']);
  this.getYearByDepId();
  this.getDepartmentById();

}

getDepartmentById(){
this.depService.getDepartmentById(this.route.snapshot.params['departmentId']).subscribe((data:any)=>{
  // console.log(data);
  this.departmentData=data;
})

}

getYearByDepId(){
  this.yearService.getYearByDepId(this.route.snapshot.params['departmentId']).subscribe((data:any)=>{
    // console.log(data);
    this.years=data;
    
  },
  (error)=>{
    console.log(error);
    console.log("Error..");
  })
}

deleteYear(yearId:number){
  Swal.fire({
    title: 'Are You Sure?',
    text: 'You will  not be able to recover deleted record! ',
    icon: 'warning',
    showCancelButton: true,
    confirmButtonText: 'Yes, delete it!',
    cancelButtonText: 'No,Keep it'
  }).then((result)=>{
    if(result.value){
      console.log(yearId);
      this.yearService.deleteYear(yearId).subscribe((data:any)=>{
        console.log(data);
        this.getYearByDepId();
       })
      
    }
  })
}

getSubjectByYearId(year:any){
  this.subjectService.getSubjectByYearId(year.yearId).subscribe((data:any)=>{
    console.log(data);
  })
  this.router.navigate(['admin/department/year/'+year.yearId])
}

updateYear(year:any){
  console.log(year);
  this.router.navigate(['/admin/update-year/'+year.yearId]);
}


}
