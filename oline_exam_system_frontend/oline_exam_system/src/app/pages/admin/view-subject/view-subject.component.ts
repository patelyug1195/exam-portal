import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartmentService } from 'src/app/services/department.service';
import { SubjectService } from 'src/app/services/subject.service';
import { YearService } from 'src/app/services/year.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-view-subject',
  templateUrl: './view-subject.component.html',
  styleUrls: ['./view-subject.component.css']
})
export class ViewSubjectComponent implements OnInit {

  subjects:any=[];
  year:any={};
  departmentName:any='';

  constructor(private route:ActivatedRoute, private subjectService:SubjectService,
    private router:Router,private yearService:YearService){}

  ngOnInit():void{
    console.log(this.route.snapshot.params['yearId'])
    this.getSubjectByYearId();
    this.getYearById();
  }

  getYearById(){
    this.yearService.getyear(this.route.snapshot.params['yearId']).subscribe((data:any)=>{
      this.year = data;
      this.departmentName = data.department.departmentName;
      // console.log(data);
    })
  }

  getSubjectByYearId(){
    this.subjectService.getSubjectByYearId(this.route.snapshot.params['yearId']).subscribe((data:any)=>{
      // console.log(data);
      this.subjects=data;
    })
  }

  updateSubject(subject:any){
    console.log(subject);
  this.router.navigate(['/admin/update-subject/'+subject.subjectId]);
 
  }

  deleteSubject(subjectId:number){
    // this.subjectService.deleteSubject(subjectId).subscribe((data:any)=>{
    //   console.log(data);
    // });

    Swal.fire({
      title: 'Are You Sure?',
      text: 'You will  not be able to recover deleted record! ',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it!',
      cancelButtonText: 'No,Keep it'
    }).then((result)=>{
      if(result.value){
        console.log(subjectId);
        this.subjectService.deleteSubject(subjectId).subscribe((data:any)=>{
            console.log(data);
            this.getSubjectByYearId();
          });
      }
    })
    
  }

  getQuizBySubjectId(element:any){
    this.router.navigate(['/admin/department/year/subject/'+element.subjectId]);

  }

}
