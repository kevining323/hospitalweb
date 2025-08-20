import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';

export const redirectLoggedUser: CanActivateFn = () => {
  const router = inject(Router);
  const user = localStorage.getItem('usuario');

  if (user) {
    const { rol } = JSON.parse(user);

    switch (rol) {
      case 'paciente':
        router.navigate(['/paciente/dashboard']);
        break;
      case 'doctor':
        router.navigate(['/doctor/dashboard']);
        break;
      case 'farmaceutico':
        router.navigate(['/farmacia/dashboard']);
        break;
    }

    return false;
  }

  return true;
};
