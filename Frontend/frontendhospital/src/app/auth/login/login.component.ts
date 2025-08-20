import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { AuthService } from '../auth.service';
import { Router } from '@angular/router';
import { NgModule } from '@angular/core';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss'],
  standalone: false,
})
export class LoginComponent {
  loginForm: FormGroup;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {
    this.loginForm = this.fb.group({
      dni: ['', [Validators.required, Validators.minLength(8)]],
      password: ['', Validators.required],
    });
  }

  onLogin() {
    if (this.loginForm.valid) {
      this.authService.login(this.loginForm.value).subscribe({
        next: (res: any) => {
          this.authService.guardarSesion(res);
          const rol = res.rol;

          if (rol === 'paciente') {
            this.router.navigate(['/paciente/dashboard']);
          } else if (rol === 'doctor') {
            this.router.navigate(['/doctor/dashboard']);
          } else if (rol === 'farmaceutico') {
            this.router.navigate(['/farmacia/dashboard']);
          } else {
            alert('Rol desconocido');
          }
        },
        error: err => {
          console.error('Error de login', err);
          alert('Credenciales incorrectas');
        },
      });
    }
  }
}
