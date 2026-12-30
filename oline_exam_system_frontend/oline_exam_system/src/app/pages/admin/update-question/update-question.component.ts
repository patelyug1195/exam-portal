import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA , MatDialogRef} from '@angular/material/dialog';
import { QuestionService } from 'src/app/services/question.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-update-question',
  templateUrl: './update-question.component.html',
  styleUrls: ['./update-question.component.css']
})
export class UpdateQuestionComponent implements OnInit{

  questionData:any=[];
  selectedValue:any='';
  constructor(public dialogRef: MatDialogRef<UpdateQuestionComponent>, @Inject(MAT_DIALOG_DATA) public data: any, private queService:QuestionService){}

  ngOnInit(): void{
    this.receiveQuestion();
  }
  
  receiveQuestion(){
    this.questionData=this.data.queData;
    console.log(this.questionData);
  }

  changeAnswer(event:any){
    console.log(event.value);
    if(event.value == "1"){
      this.questionData.answer[0].isCorrect = true;
      this.questionData.answer[1].isCorrect = false;
      this.questionData.answer[2].isCorrect = false;
      this.questionData.answer[3].isCorrect = false;
    }
    else if(event.value == "2"){
      this.questionData.answer[0].isCorrect = false;
      this.questionData.answer[1].isCorrect = true;
      this.questionData.answer[2].isCorrect = false;
      this.questionData.answer[3].isCorrect = false;
    }
    else if(event.value == "3"){
      this.questionData.answer[0].isCorrect = false;
      this.questionData.answer[1].isCorrect = false;
      this.questionData.answer[2].isCorrect = true;
      this.questionData.answer[3].isCorrect = false;
    }
    else if(event.value == "4"){
      this.questionData.answer[0].isCorrect = false;
      this.questionData.answer[1].isCorrect = false;
      this.questionData.answer[2].isCorrect = false;
      this.questionData.answer[3].isCorrect = true;
    }

  }

  formSubmit(question:any){
    console.log(question);

    this.queService.updateQuestion(question).subscribe((data:any)=>{
      console.log(data);
      Swal.fire('Success','Question updated succesfully..!!','success');
      this.dialogRef.close(true);
    });

  }
}
