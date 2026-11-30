import { Component, inject } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';
import Keycloak from 'keycloak-js';
import { LoadingService } from '../services/loading.service';

@Component({
  selector: 'app-navbar',
  imports: [RouterLink, RouterLinkActive],
  templateUrl: './navbar.html'
})
export class Navbar {
  protected loadingService = inject(LoadingService);
  private keycloak = inject(Keycloak);

  username = this.keycloak.tokenParsed?.['preferred_username'] as string | undefined;
  isAdmin = this.keycloak.hasRealmRole('ADMIN');

  logout() {
    this.keycloak.logout({ redirectUri: window.location.origin });
  }
}
