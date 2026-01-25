import { Component } from '@angular/core';
import { ApiService } from './services/api.service';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.component.html'
})
export class AppComponent {
  status = 'Loading...';

  constructor(private api: ApiService) {
    this.api.getText('health').subscribe({
      next: res => this.status = res.status,
      error: err => {
        console.error(err);
        this.status = 'Backend not reachable';
      }
    });
  }
}
