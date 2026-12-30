import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import {MatDividerModule} from '@angular/material/divider';
import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { LoginComponent } from './pages/login/login.component';
import { HomeComponent } from './pages/home/home.component';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { NavbarComponent } from './component/navbar/navbar.component';
import {MatInputModule} from '@angular/material/input';
import {MatFormFieldModule} from '@angular/material/form-field';
import {MatButtonModule} from '@angular/material/button';
import {MatCardModule} from '@angular/material/card';
import {MatToolbarModule} from '@angular/material/toolbar';
import {MatIconModule} from '@angular/material/icon';
import { FormsModule } from '@angular/forms';
import {MatSnackBarModule} from '@angular/material/snack-bar';
import {HttpClientModule} from '@angular/common/http';
import { authInterceptorProviders } from './services/auth.interceptor';
import { AdminDashboardComponent } from './pages/admin/admin-dashboard/admin-dashboard.component';
import { UserDashboardComponent } from './pages/user/user-dashboard/user-dashboard.component';
import {MatListModule} from '@angular/material/list';
import { SidebarComponent } from './pages/admin/sidebar/sidebar.component';
import { ViewDepartmentComponent } from './pages/admin/view-department/view-department.component';
import { AddDepartmentComponent } from './pages/admin/add-department/add-department.component';
import { ViewYearComponent } from './pages/admin/view-year/view-year.component';
import { AddYearComponent } from './pages/admin/add-year/add-year.component';
import {MatSelectModule} from '@angular/material/select';
import { FlexLayoutModule } from '@angular/flex-layout';
import { DetailsDepartmentComponent } from './pages/admin/details-department/details-department.component';
import { AddStudentComponent } from './pages/admin/add-student/add-student.component';
import { ReactiveFormsModule } from '@angular/forms';
import { AddSubjectComponent } from './pages/admin/add-subject/add-subject.component';
import { ViewSubjectComponent } from './pages/admin/view-subject/view-subject.component';
import { UpdateDepartmentComponent } from './pages/admin/update-department/update-department.component';
import { UpdateYearComponent } from './pages/admin/update-year/update-year.component';
import { YearDetailsComponent } from './pages/admin/year-details/year-details.component';
import { StudentDetailsComponent } from './pages/admin/student-details/student-details.component';
import { SubjectDetailsComponent } from './pages/admin/subject-details/subject-details.component';
import {MatTableModule} from '@angular/material/table';
import { UpdateSubjectComponent } from './pages/admin/update-subject/update-subject.component';
import { UpdateStudentComponent } from './pages/admin/update-student/update-student.component';
import { AddQuizComponent } from './pages/admin/add-quiz/add-quiz.component';
import { QuizDetailsComponent } from './pages/admin/quiz-details/quiz-details.component';
import {MatRadioModule} from '@angular/material/radio';
import {MatSlideToggleModule} from '@angular/material/slide-toggle';
import { UpdateQuizComponent } from './pages/admin/update-quiz/update-quiz.component';
import { AddQuestionComponent } from './pages/admin/add-question/add-question.component';
import { QuestionDetailsComponent } from './pages/admin/question-details/question-details.component';
import { ViewQuizComponent } from './pages/admin/view-quiz/view-quiz.component';
import { ViewQuestionComponent } from './pages/admin/view-question/view-question.component';
import {MatDialogModule} from '@angular/material/dialog';
import { UpdateQuestionComponent } from './pages/admin/update-question/update-question.component';
import { UserSidebarComponent } from './pages/user/user-sidebar/user-sidebar.component';
import { UserQuizComponent } from './pages/user/user-quiz/user-quiz.component';
import { UserHomeComponent } from './pages/user/user-home/user-home.component';
import { AdminHomeComponent } from './pages/admin/admin-home/admin-home.component';
import { InstructionComponent } from './pages/user/instruction/instruction.component';
import { QuizStartComponent } from './pages/user/quiz-start/quiz-start.component';
import { DatePipe } from '@angular/common';
import {MatProgressSpinnerModule} from '@angular/material/progress-spinner';
import {MatSidenavModule} from '@angular/material/sidenav';
import {MatPaginatorModule} from '@angular/material/paginator';
import { UserProfileComponent } from './pages/user/user-profile/user-profile.component';
import { ChangePasswordComponent } from './pages/user/change-password/change-password.component';
import { ResultComponent } from './pages/user/result/result.component';
import { ForgotPasswordComponent } from './pages/forgot-password/forgot-password.component';
import { AttempQuizComponent } from './pages/admin/attemp-quiz/attemp-quiz.component';
import { QuizInfoComponent } from './pages/admin/quiz-info/quiz-info.component';
import { AdminProfileComponent } from './pages/admin/admin-profile/admin-profile.component';
import { AdminChangePasswordComponent } from './pages/admin/admin-change-password/admin-change-password.component';
import { Ng2SearchPipeModule } from 'ng2-search-filter';
import { QuizAttemptComponent } from './pages/user/quiz-attempt/quiz-attempt.component';
import { GrafanaDashboardComponent } from './pages/admin/grafana-dashboard/grafana-dashboard.component';
import { AdminMaterialsComponent } from './pages/admin/admin-materials/admin-materials.component';
import { UserMaterialsComponent } from './pages/user/user-materials/user-materials.component';


@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    HomeComponent,
    NavbarComponent,
    AdminDashboardComponent,
    UserDashboardComponent,
    SidebarComponent,
    ViewDepartmentComponent,
    AddDepartmentComponent,
    ViewYearComponent,
    AddYearComponent,
    DetailsDepartmentComponent,
    AddStudentComponent,
    AddSubjectComponent,
    ViewSubjectComponent,
    UpdateDepartmentComponent,
    UpdateYearComponent,
    YearDetailsComponent,
    StudentDetailsComponent,
    SubjectDetailsComponent,
    UpdateSubjectComponent,
    UpdateStudentComponent,
    AddQuizComponent,
    QuizDetailsComponent,
    UpdateQuizComponent,
    AddQuestionComponent,
    QuestionDetailsComponent,
    ViewQuizComponent,
    ViewQuestionComponent,
    UpdateQuestionComponent,
    UserSidebarComponent,
    UserQuizComponent,
    UserHomeComponent,
    AdminHomeComponent,
    InstructionComponent,
    QuizStartComponent,
    UserProfileComponent,
    ChangePasswordComponent,
    ResultComponent,
    ForgotPasswordComponent,
    AttempQuizComponent,
    QuizInfoComponent,
    AdminProfileComponent,
    AdminChangePasswordComponent,
    QuizAttemptComponent,
    GrafanaDashboardComponent,
    AdminMaterialsComponent,
    UserMaterialsComponent,
   
    
    
    
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    BrowserAnimationsModule,
    MatInputModule,
    MatFormFieldModule,
    MatButtonModule,
    MatCardModule,
    MatToolbarModule,
    MatIconModule,
    FormsModule,
    MatSnackBarModule,
    HttpClientModule,
    MatListModule,
    MatSelectModule,
    FlexLayoutModule,
    ReactiveFormsModule,
    MatTableModule,
    MatRadioModule,
    MatSlideToggleModule,
    MatDialogModule,
    MatProgressSpinnerModule,
    MatSidenavModule,
    MatPaginatorModule,
    Ng2SearchPipeModule,
    
  ],
  providers: [authInterceptorProviders,DatePipe],
  bootstrap: [AppComponent]
})
export class AppModule { }// appmodule.ts
