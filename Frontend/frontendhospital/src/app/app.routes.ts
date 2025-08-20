import { Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { redirectLoggedUser } from '../guards/redirect.guard';

export const routes: Routes = [
  {
    path: 'auth',
    loadChildren: () =>
      import('./auth/auth.module').then((m) => m.AuthModule),
  },
  {
    path: 'doctor',
    loadChildren: () =>
      import('./doctor/doctor.module').then((m) => m.DoctorModule),
  },
  {
    path: 'paciente',
    loadChildren: () =>
      import('./paciente/paciente.module').then((m) => m.PacienteModule),
  },
  {
    path: 'farmaceutico',
    loadChildren: () =>
      import('./farmaceutico/farmaceutico.module').then((m) => m.FarmaceuticoModule),
  },
  {
    path: '',
    redirectTo: 'auth/login',
    pathMatch: 'full',
  },
];
