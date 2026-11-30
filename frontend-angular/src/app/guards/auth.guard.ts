import { CanActivateFn, Router } from '@angular/router';
import { inject } from '@angular/core';
import Keycloak from 'keycloak-js';

export const authGuard: CanActivateFn = (route) => {
  const keycloak = inject(Keycloak);
  const router = inject(Router);
  if (!keycloak.authenticated) {
    keycloak.login({ redirectUri: window.location.origin + router.getCurrentNavigation()?.finalUrl?.toString() });
    return false;
  }
  const roles: string[] = route.data['roles'] ?? [];
  if (roles.length === 0 || roles.some((role) => keycloak.hasRealmRole(role))) {
    return true;
  }
  return router.createUrlTree(['/orders']);
};
