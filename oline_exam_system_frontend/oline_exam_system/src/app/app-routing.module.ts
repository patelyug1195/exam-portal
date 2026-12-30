import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AppComponent } from './app.component';
import { AddDepartmentComponent } from './pages/admin/add-department/add-department.component';
import { AddQuizComponent } from './pages/admin/add-quiz/add-quiz.component';
import { AddStudentComponent } from './pages/admin/add-student/add-student.component';
import { AddSubjectComponent } from './pages/admin/add-subject/add-subject.component';
import { AddYearComponent } from './pages/admin/add-year/add-year.component';
import { AdminDashboardComponent } from './pages/admin/admin-dashboard/admin-dashboard.component';
import { AdminHomeComponent } from './pages/admin/admin-home/admin-home.component';
import { DetailsDepartmentComponent } from './pages/admin/details-department/details-department.component';
import { QuizDetailsComponent } from './pages/admin/quiz-details/quiz-details.component';
import { StudentDetailsComponent } from './pages/admin/student-details/student-details.component';
import { SubjectDetailsComponent } from './pages/admin/subject-details/subject-details.component';
import { UpdateDepartmentComponent } from './pages/admin/update-department/update-department.component';
import { UpdateQuizComponent } from './pages/admin/update-quiz/update-quiz.component';
import { UpdateStudentComponent } from './pages/admin/update-student/update-student.component';
import { UpdateSubjectComponent } from './pages/admin/update-subject/update-subject.component';
import { UpdateYearComponent } from './pages/admin/update-year/update-year.component';
import { ViewDepartmentComponent } from './pages/admin/view-department/view-department.component';
import { ViewQuestionComponent } from './pages/admin/view-question/view-question.component';
import { ViewQuizComponent } from './pages/admin/view-quiz/view-quiz.component';
import { ViewSubjectComponent } from './pages/admin/view-subject/view-subject.component';
import { ViewYearComponent } from './pages/admin/view-year/view-year.component';
import { YearDetailsComponent } from './pages/admin/year-details/year-details.component';
import { ForgotPasswordComponent } from './pages/forgot-password/forgot-password.component';
import { HomeComponent } from './pages/home/home.component';
import { LoginComponent } from './pages/login/login.component';
import { ChangePasswordComponent } from './pages/user/change-password/change-password.component';
import { InstructionComponent } from './pages/user/instruction/instruction.component';
import { QuizStartComponent } from './pages/user/quiz-start/quiz-start.component';
import { ResultComponent } from './pages/user/result/result.component';
import { UserDashboardComponent } from './pages/user/user-dashboard/user-dashboard.component';
import { UserHomeComponent } from './pages/user/user-home/user-home.component';
import { UserProfileComponent } from './pages/user/user-profile/user-profile.component';
import { UserQuizComponent } from './pages/user/user-quiz/user-quiz.component';
import { AdminGuard } from './services/admin.guard';
import { UserGuard } from './services/user.guard';
import { AttempQuizComponent } from './pages/admin/attemp-quiz/attemp-quiz.component';
import { AdminProfileComponent } from './pages/admin/admin-profile/admin-profile.component';
import { AdminChangePasswordComponent } from './pages/admin/admin-change-password/admin-change-password.component';
import { QuizAttemptComponent } from './pages/user/quiz-attempt/quiz-attempt.component';
import { GrafanaDashboardComponent } from './pages/admin/grafana-dashboard/grafana-dashboard.component';
import { AdminMaterialsComponent } from './pages/admin/admin-materials/admin-materials.component';
import { UserMaterialsComponent } from './pages/user/user-materials/user-materials.component';

const routes: Routes = [
  {
    path:'',
    component:HomeComponent,
    pathMatch:'full',
  },
  {
    path:'login',
    component:LoginComponent,
    pathMatch:'full',
  },
  {
    path:'forgot-password',
    component:ForgotPasswordComponent,
  },
  {
    path:'admin',
    component: AdminDashboardComponent,
    canActivate:[AdminGuard],
    children:[
      {
        path:'',
        redirectTo:'home',
        pathMatch: 'full'
      },
      {
        path:'home',
        component:AdminHomeComponent,
      },
      {
        path:'profile',
        component:AdminProfileComponent,
      },
      {
        path:'profile/change-password',
        component:AdminChangePasswordComponent,
      },
      {
        path:'department',
        component:ViewDepartmentComponent,
      },
      {
        path:'add-department',
        component:AddDepartmentComponent,
      },
      {
        path:'update-department/:departmentId',
        component:UpdateDepartmentComponent,
      },
      // {
      //   path:'department/:departmentId',
      //   component:DetailsDepartmentComponent,
      // },
      {
        path:'year-details',
        component:YearDetailsComponent,
      },
      {
        path:'department/:departmentId',
        component:ViewYearComponent,
      },
      {
        path:'add-year',
        component:AddYearComponent,
      },
      {
        path:'update-year/:yearId',
        component:UpdateYearComponent,
      },
      {
        path:'department/year/:yearId',
        component:ViewSubjectComponent,
      },
      {
        path:'add-student',
        component:AddStudentComponent,
      },
      {
        path:'student-details',
        component:StudentDetailsComponent,
      },
      {
        path:'update-student/:studentId',
        component:UpdateStudentComponent,
      },
      {
        path:'add-subject',
        component:AddSubjectComponent,
      },
      {
        path:'subject-details',
        component:SubjectDetailsComponent,
      },
      {
        path:'update-subject/:subjectId',
        component:UpdateSubjectComponent,
      },
      {
        path:'quiz-details',
        component:QuizDetailsComponent,
      },
      {
        path:'add-quiz',
        component:AddQuizComponent,
      },
      {
        path:'update-quiz/:quizId',
        component:UpdateQuizComponent,
      },
      {
        path:'department/year/subject/:subjectId',
        component:ViewQuizComponent,
      },
      {
        path:'department/year/subject/quiz/:quizId',
        component:ViewQuestionComponent,
      },
      {
        path:'quiz-details/:quizId/attempt',
        component:AttempQuizComponent,
      },
      {
        path:'dashboard',
        component:GrafanaDashboardComponent,
      },
      {
        path:'materials',
        component:AdminMaterialsComponent,
      }
    ]
  },
  {
    path:'user',
    component: UserDashboardComponent,
    canActivate: [UserGuard],
    children:[
      {
        path:'',
        redirectTo:'home',
        pathMatch: 'full'
      },
      {
        path:'home',
        component: UserHomeComponent,
      },
      {
        path:'quiz/instruction/:quizId',
        component: InstructionComponent,
      },
      {
        path:'profile',
        component: UserProfileComponent,
      },
      {
        path:'profile/change-password',
        component:ChangePasswordComponent
      },
      {
        path:'quiz/:quizId/result',
        component:ResultComponent,
      },
      {
        path:'attempted',
        component:QuizAttemptComponent,
      },
      {
        path:'materials',
        component:UserMaterialsComponent,
      },
    ]
  },
  {
    path:'quiz/start/:quizId',
    component: QuizStartComponent,
    canActivate: [UserGuard],
  }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }