import { ChangeDetectorRef, Component, OnInit, ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { StudentService } from 'src/app/services/student.service';
import Swal from 'sweetalert2';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';
import { Observable } from 'rxjs';

@Component({
  selector: 'app-student-details',
  templateUrl: './student-details.component.html',
  styleUrls: ['./student-details.component.css']
})
export class StudentDetailsComponent implements OnInit{

  students:any=[];
  displayedColumns:string[]=['firstname','lastname','email','username','phone','department','year','action'];
  dataSource!: MatTableDataSource<any>;
  

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  constructor(private stuService:StudentService,private router:Router){}

  ngOnInit():void{
    this.getAllStudent();
  }

  applyFilter(event: Event) {
    const filterValue = (event.target as HTMLInputElement).value;
    this.dataSource.filter = filterValue.trim().toLowerCase();

    if (this.dataSource.paginator) {
      this.dataSource.paginator.firstPage();
    }
  }


  getAllStudent(){
    this.stuService.getAllStudent().subscribe((data:any)=>{
      this.students=data;
      console.log(data);
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    });
  }

  deleteStudent(studentId:number){
    // this.stuService.deleteStudent(studentId).subscribe((data:any)=>{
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
        this.stuService.deleteStudent(studentId).subscribe((data:any)=>{
        console.log(data);
        this.getAllStudent();
       });
       
      }
    })

  }

  updateStudent(student:any){
    console.log(student);
    this.router.navigate(['/admin/update-student/'+student.studentId]);
  }
}
