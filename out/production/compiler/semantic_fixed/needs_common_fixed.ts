import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-needs-common-fixed',
  standalone: true,
  imports: [CommonModule], // ✅ import CommonModule
  template: `
    <div *ngIf="flag">Visible</div>
    <ul>
      <li *ngFor="let x of items">{{ x }}</li>
    </ul>
  `
})
export class NeedsCommonFixedComponent {
  flag = true;
  items = [1, 2, 3];
}
