import { Component } from '@angular/core';

@Component({
  selector: 'app-needs-common',
  // ❌ standalone بدون CommonModule ومع ذلك نستخدم ngIf/ngFor
  standalone: true,
  imports: [],
  template: `
    <div *ngIf="flag">Visible</div>
    <li *ngFor="let x of items">{{ x }}</li>
  `
})
export class NeedsCommonComponent {
  flag = true;
  items = [1, 2, 3];
}