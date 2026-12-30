import { Component, OnInit,ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { SubjectService } from 'src/app/services/subject.service';
import Swal from 'sweetalert2';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort} from '@angular/material/sort';
import {MatTableDataSource} from '@angular/material/table';

@Component({
  selector: 'app-subject-details',
  templateUrl: './subject-details.component.html',
  styleUrls: ['./subject-details.component.css']
})
export class SubjectDetailsComponent implements OnInit{

  subjects:any=[];
  page: number = 1;
  count: number = 0;
  tableSize: number = 8;
  tableSizes: any = [3, 6, 9, 12];

  displayedColumns:string[]=['name','department', 'year', 'action'];
  dataSource!: MatTableDataSource<any>;
  searchText:any='';

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;
  constructor(private subjectService:SubjectService,private router:Router){}

  ngOnInit():void{
    this.getAllSubject();
  }

  getAllSubject(){
    this.subjectService.getAllSubject().subscribe((data:any)=>{
      console.log(data);
      this.subjects=data;
      this.dataSource = new MatTableDataSource(data);
      this.dataSource.sort = this.sort;
      this.dataSource.paginator = this.paginator;
    });
  }

  applyFilter(event: Event) {
    const filterValue = (event.target as HTMLInputElement).value;
    console.log(filterValue);
    this.dataSource.filter = filterValue.trim().toLowerCase();
  }

  updateSubject(subject:any){
    console.log(subject);
  this.router.navigate(['/admin/update-subject/'+subject.subjectId]);
 
  }

  deleteSubject(subjectId:number){

    Swal.fire({
      title: 'Are You Sure?',
      text: 'You will  not be able to recover deleted record! ',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it!',
      cancelButtonText: 'No,Keep it'
    }).then((result:any)=>{
      if(result.value){
        console.log(subjectId);
        this.subjectService.deleteSubject(subjectId).subscribe((data:any)=>{
            console.log(data);
            this.getAllSubject();
          });
      }
    })
    
  }

  onTableDataChange(event: any) {
    this.page = event;
    this.getAllSubject();
  }

  onTableSizeChange(event: any): void {
    this.tableSize = event.target.value;
    this.page = 1;
    this.getAllSubject();
  }

  getQuizBySubjectId(element:any){
    this.router.navigate(['/admin/department/year/subject/'+element.subjectId]);
  }



}
